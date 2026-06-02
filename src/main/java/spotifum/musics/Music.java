package spotifum.musics;

import java.io.Serializable;
import java.util.*;

public class Music implements Serializable {
    private final UUID mid;
    private String name;
    private String artist;
    private String label;
    private String lyrics;
    private List<String> music;
    private String genre;
    private int duration;

    public Music(String name, String artist, String label, String lyrics, List<String> music, String genre, int duration) {
        this.name = name;
        this.artist = artist;
        this.label = label;
        this.lyrics = lyrics;
        this.music = music;
        this.genre = genre;
        this.duration = duration;
        this.mid = UUID.randomUUID();
    }

    public Music(Music c){
        this.name = c.getName();
        this.artist = c.getArtist();
        this.label = c.getLabel();
        this.lyrics = c.getLyrics();
        this.music = c.getMusic();
        this.genre = c.getGenre();
        this.duration = c.getDuration();
        this.mid = c.getMid();
    }

    public Music(){
        this.mid = UUID.randomUUID();
        this.name = "";
        this.artist = "";
        this.label = "";
        this.lyrics = "";
        this.music = new ArrayList<>();
        this.genre = "";
        this.duration = 0;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setLyrics(String lyrics) {
        this.lyrics = lyrics;
    }

    public void setMusic(List<String> music) {
        this.music = music != null ? new ArrayList<>(music) : new ArrayList<>();
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public UUID getMid() {
        return this.mid;
    }

    public String getName(){
        return this.name;
    }

    public String getArtist(){
        return this.artist;
    }

    public String getLabel(){
        return this.label;
    }

    public String getLyrics(){
        return this.lyrics;
    }

    public List<String> getMusic(){
        return this.music != null ? new ArrayList<>(this.music) : new ArrayList<>();
    }

    public String getGenre(){
        return this.genre;
    }

    public int getDuration(){
        return this.duration;
    }

    private String formatDuration(int duration){
        int  minutes = duration/60;
        int seconds = duration%60;
        return String.format("%02d:%02d", minutes, seconds);
    }

    public String toString() {
        String header = String.format(
                """
                ╭────────────────────────────────────────────────╮
                │%-48s│
                │%-48s│
                │%-48s│
                ├────────────────────────────────────────────────┤
                """,
                "  🎵 " + String.format("%-42s", name),
                "  🎤 " + String.format("%-42s", artist),
                "  ⏱ " + String.format("%-42s", formatDuration(duration))
        );

        String body;
        if (lyrics == null || lyrics.isEmpty()) {
            body = "│" + " ".repeat(46) + "  │\n" +
                    "│  %-44s  │\n".formatted("(No lyrics available)") +
                    "│" + " ".repeat(46) + "  │\n";
        } else {
            body = formatLyrics(lyrics) + "\n";
        }

        String footer = "╰────────────────────────────────────────────────╯";

        return header + body + footer;
    }

    private String formatLyrics(String lyrics) {
        int maxWidth = 46;
        StringBuilder result = new StringBuilder();
        String[] lines = lyrics.split("\n");

        for (String line : lines) {
            if (line.isEmpty()) {
                result.append("│  %-46s│\n".formatted(""));
                continue;
            }

            while (line.length() > maxWidth) {
                int breakPoint = line.lastIndexOf(' ', maxWidth);
                if (breakPoint <= 0) breakPoint = maxWidth;
                String part = line.substring(0, breakPoint).trim();
                result.append("│  %-46s│\n".formatted(part));
                line = line.substring(breakPoint).trim();
            }
            result.append("│  %-46s│".formatted(line));
        }

        return result.toString();
    }

    public Music clone(){
        return new Music(this);
    }

    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Music musica = (Music) o;

        return (this.duration == musica.getDuration() &&
                this.name.equals(musica.getName()) &&
                this.artist.equals(musica.getArtist()) &&
                this.genre.equals(musica.getGenre()) &&
                this.label.equals(musica.getLabel()) &&
                this.lyrics.equals(musica.getLyrics())) || this.mid.equals(musica.getMid());
    }
}