package spotifum.musics;

import java.io.Serializable;
import java.util.*;
import java.util.stream.Collectors;

public class Album implements Serializable {
    private final UUID albumId;
    private String name;
    private String creator;
    private List<Music> musics;

    public Album(String name, String creator) {
        this.albumId = UUID.randomUUID();
        this.name = name;
        this.creator = creator;
        this.musics = new ArrayList<>();
    }

    public Album(Album al){
        this.albumId = al.getAlbumId();
        this.name = al.getName();
        this.creator = al.getCreator();
        this.musics = al.getMusics().stream().map(Music::clone).collect(Collectors.toList());
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public String getCreator() {
        return creator;
    }

    public UUID getAlbumId() {
        return albumId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Music> getMusics() {
        return this.musics.stream().map(Music::clone).collect(Collectors.toList());
    }

    public void addMusic(Music music) {
        try {
            if (musics.contains(music)) {
                System.out.println("[app-log] Music '" + music.getName() + "' already exists!");
                return;
            }

            musics.add(music);
            System.out.println("[app] music '" + music.getName() + "' added successfully!");
        }catch (Exception e){
            System.out.println("[app-log] error adding music '" + music.getName() + "'!");
        }
    }

    public void addMusicAtIndex(Music music, int index) {
        if (musics.contains(music)) {
            System.out.println("[app-log] music '" + music.getName() + "' already exists!");
            return;
        }

        musics.add(index , music);
        System.out.println("[app] music '" + music.getName() + "' added successfully!");
    }

    public void removeMusic(UUID mid) {
        musics.removeIf(m -> m.getMid().equals(mid));
    }


    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("╭────────────────────────────────────────────────╮\n");
        sb.append(String.format("│  \uD83D\uDCD3 %-43s│\n", "Album: " + this.name));
        sb.append("├────────────────────────────────────────────────┤\n");

        if (!musics.isEmpty()) {
            sb.append(String.format("│  \uD83C\uDFB5 Tracks:%-36s│\n", ""));
            musics.stream()
                    .map(Music::getName)
                    .forEach(track -> sb.append(String.format("│  • %-44s│\n", track)));
        } else {
            sb.append(String.format("│  \uD83C\uDFB5 %-43s│\n", "No tracks in this album"));
        }

        sb.append("╰────────────────────────────────────────────────╯");

        return sb.toString();
    }

    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Album album = (Album) o;

        return (this.name.equals(album.getName()) &&
                this.musics.equals(album.getMusics())) ||
                this.albumId.equals(album.getAlbumId());
    }

    public Album clone(){
        return new Album(this);
    }
}
