package spotifum.musics;

import java.io.Serializable;
import java.util.*;
import java.util.stream.Collectors;

public class Artist implements Serializable {
    private final UUID aid;
    private String email;
    private String username;
    private Map<UUID, Music> tracks;
    private Map<UUID, Album> albums;

    public Artist() {
        this.aid = UUID.randomUUID();
        this.email = "";
        this.username = "";
        this.tracks = new HashMap<>();
        this.albums = new HashMap<>();
    }

    public Artist(String email, String username) {
        this.aid = UUID.randomUUID();
        this.email = email;
        this.username = username;
        this.tracks = new HashMap<>();
        this.albums = new HashMap<>();
    }

    public Artist(Artist artist) {
        this.aid = artist.getArtistId();
        this.email = artist.getEmail();
        this.username = artist.getUsername();
        this.tracks = new HashMap<>(artist.getTracks());
        this.albums = artist.getAlbums().entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> new Album(entry.getValue())
                ));
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    public Map<UUID, Music> getTracks() {
        return this.tracks.entrySet()
                .stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                ));
    }

    public UUID getArtistId(){
        return this.aid;
    }

    public void addAlbum(Album album) {
        this.albums.put(album.getAlbumId(), album);
    }

    public void updateAlbum(Album album) {
        this.albums.replace(album.getAlbumId(), album);
    }

    public void removeAlbum(UUID albumid) {
        this.albums.remove(albumid);
    }

    public Map<UUID, Album> getAlbums() {
        return albums.entrySet()
                .stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> new Album(entry.getValue())
                ));
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void addMusic(Music music) {
        tracks.put(music.getMid(), music);
    }

    public int removeMusic(Music music) {
        UUID mid = music.getMid();

        boolean removed = tracks.remove(mid) != null;

        for (Album album : albums.values()) {
            album.removeMusic(mid);
        }

        return removed ? 1 : 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int boxWidth = 50;
        int contentWidth = boxWidth - 4;

        // Header
        sb.append("╭────────────────────────────────────────────────╮\n");
        sb.append(String.format("│  \uD83C\uDFA7 %-42s │\n", "Artist: " + this.username));
        sb.append(String.format("│  ✉️ %-42s │\n", "Email: " + this.email));
        sb.append("├────────────────────────────────────────────────┤\n");

        if (!tracks.isEmpty()) {
            sb.append(String.format("│  \uD83C\uDFB5 Tracks:%-36s│\n", ""));

            tracks.values().stream()
                    .map(Music::getName)
                    .forEach(track -> sb.append(String.format("│  • %-44s│\n", track)));
        } else {
            sb.append(String.format("│  \uD83C\uDFB5 %-43s│\n", "No tracks"));
        }

        sb.append("├────────────────────────────────────────────────┤\n");
        if (!albums.isEmpty()) {
            sb.append(String.format("│  \uD83D\uDCD3 Albums:%-36s│\n", ""));
            albums.values().stream()
                    .map(Album::getName)
                    .forEach(album -> sb.append(String.format("│  • %-44s│\n", album)));
        } else {
            sb.append(String.format("│  \uD83D\uDCD3 %-43s│\n", "No albums"));
        }

        sb.append("╰────────────────────────────────────────────────╯");

        return sb.toString();
    }

    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Artist artist = (Artist) o;

        return (this.email.equals(artist.getEmail()) &&
                this.tracks.equals(artist.getTracks()) &&
                this.albums.equals(artist.getAlbums()) &&
                this.username.equals(artist.getUsername())) ||
                this.aid.equals(artist.getArtistId());
    }
}
