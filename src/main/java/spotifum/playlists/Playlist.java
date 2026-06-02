package spotifum.playlists;

import spotifum.musics.*;

import java.io.Serializable;
import java.util.*;
import java.util.stream.Collectors;

public abstract class Playlist implements PlaylistInterface, Serializable {
    private final UUID id;
    private String owner;
    private String name;
    private final List<Music> tracks;
    private int currentTrackIndex;
    private boolean _public;

    public Playlist(){
        this.id = UUID.randomUUID();
        this.name = "";
        this.owner = "spotifum";
        this.tracks = new ArrayList<>();
        this.currentTrackIndex = 0;
        this._public = true;
    }

    public Playlist(String name, String username) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.owner = username;
        this.tracks = new ArrayList<>();
        this.currentTrackIndex = 0;
        this._public = true;
    }

    public Playlist(Playlist p) {
        this.id = p.getId();
        this.name = p.getName();
        this.owner = p.getOwner();
        this.tracks = p.getTracks().stream().map(Music::clone).toList();
        this.currentTrackIndex = p.getCurrentTrackIndex();
        this._public = p.isPublic();
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPublic(boolean state){
        this._public = state;
    }

    public void setCurrentTrackIndex(int currentTrackIndex) {
        this.currentTrackIndex = currentTrackIndex;
    }

    public String getName(){
        return this.name;
    }

    public String getOwner(){
        return this.owner;
    }

    public List<Music> getTracks() {
        return new ArrayList<>(this.tracks);
    }

    public UUID getId() {
        return id;
    }

    public boolean isPublic() {
        return _public;
    }

    public int getCurrentTrackIndex() {
        return this.currentTrackIndex;
    }

    public void addMusic(Music m){
        this.tracks.add(m);
    }

    public void addMusicToIndex(Music m, int index){
        this.tracks.add(index, m);
    }

    public void addAlbum(Album album){
        for (Music m : album.getMusics()){
            this.tracks.add(m);
        }
    }

    private void adjustCurrentIndex() {
        if (tracks.isEmpty()) {
            currentTrackIndex = 0;
        } else {
            currentTrackIndex = Math.min(currentTrackIndex, tracks.size() - 1);
        }
    }

    public boolean removeMusic(Music music) {
        boolean removed = tracks.removeIf(m -> m != null && m.equals(music));
        if (removed) adjustCurrentIndex();
        return removed;
    }

    public Music playCurrent(){
        if (tracks.isEmpty()) {
            System.out.println("[app] empty playlist");
            return null;
        }
        return this.tracks.get(this.currentTrackIndex);
    }

    public boolean contains(Music m) {
        return tracks.contains(m);
    }

    public int getTotalDuration() {
        return tracks.stream()
                .filter(Objects::nonNull)
                .mapToInt(Music::getDuration)
                .sum();
    }

    public boolean equals(Object obj) {
        if (obj == this) return  true;

        if (obj == null || obj.getClass() != this.getClass()) return false;

        Playlist other = (Playlist)obj;
        return (this.name.equals(other.getName()) &&
                this.tracks.equals(other.tracks)) || this.id.equals(other.getId());
    }

    public boolean isEmpty() {
        return this.tracks.isEmpty();
    }

    public abstract Music nextTrack();
    public abstract Music previousTrack();
    public abstract boolean canSkip();

    public abstract Playlist clone();

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int boxWidth = 50;
        int contentWidth = boxWidth - 4;

        sb.append("╭────────────────────────────────────────────────╮\n");
        sb.append(String.format("│  \uD83C\uDFB5 %-42s │\n", "Playlist: " + this.name));
        sb.append(String.format("│  \uD83D\uDC64 %-42s │\n", "Owner: " + this.owner));
        sb.append(String.format("│  \uD83D\uDD13 %-42s │\n",
                "Public: " + (this._public ? "yes" : "no")));
        sb.append("├────────────────────────────────────────────────┤\n");

        sb.append(String.format("│  \uD83D\uDCC3 Tracks:%-36s│\n", ""));

        if (!tracks.isEmpty()) {
            tracks.stream()
                    .filter(Objects::nonNull)
                    .forEach(music -> {
                        String line = "• " + music.getName() + " - " + music.getArtist();
                        sb.append(String.format("│  %-46s│\n", line));
                    });
        } else {
            sb.append(String.format("│  %-46s│\n", "No tracks available"));
        }

        sb.append("╰────────────────────────────────────────────────╯");

        return sb.toString();
    }
}