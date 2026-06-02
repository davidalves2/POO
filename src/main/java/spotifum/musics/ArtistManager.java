package spotifum.musics;

import spotifum.exceptions.*;
import spotifum.playlists.*;
import spotifum.users.*;
import spotifum.utils.ConsoleColors;

import java.io.Serializable;
import java.util.*;
import java.util.stream.Collectors;

public class ArtistManager implements Serializable {
    private Map<String, Artist> artists;

    public ArtistManager(){
        this.artists = new HashMap<>();
    }

    public Artist createArtist(String email, String username){
        return new Artist(email, username);
    }

    public void insertArtist(Artist artist) throws EntityAlreadyExistsException {
        String email = artist.getEmail().toLowerCase();
        if (artists.containsKey(email)) {
            throw new EntityAlreadyExistsException("artist with email \"" + email + "\" already exists!");
        }
        artists.put(email, artist);
    }

    public void updateArtistEmail(Artist artist, String newEmail, String oldEmail) {
        if (artists.remove(oldEmail)==null);
        this.artists.put(newEmail, artist);
    }

    public void updateArtist(Artist artist) throws EntityNotFoundException {
        String email = artist.getEmail().toLowerCase();
        Artist a = artists.get(email);

        if (a==null) throw new EntityNotFoundException("[app-log] artist with email: " + email + " does not exist!");

        this.artists.put(email, artist);
    }

    public boolean existArtistWithEmail(String email){
        return this.artists.containsKey(email.toLowerCase());
    }

    public Artist getArtist(String email) throws EntityNotFoundException {
        Artist a = this.artists.get(email.toLowerCase());

        if (a == null) {
            throw new EntityNotFoundException(email);
        }

        return a;
    }

    public Artist searchArtist(String name, UUID musicName){
        for  (Artist a : this.artists.values()) {
            if (a.getUsername().equals(name)) {
                for (Music m : a.getTracks().values()){
                    if (m.getMid().equals(musicName)) {
                        return a;
                    }
                }
            }
        }
        return null;
    }

    public int addMusic(String email, String name, String artist, String label, String lyrics, List<String> partiture, String genre, int duration) throws EntityNotFoundException{
        Artist a = this.artists.get(email.toLowerCase());

        if (a == null) throw new EntityNotFoundException(email);

        a.addMusic(new Music(name, artist, label, lyrics, partiture, genre, duration));

        return 1;
    }

    public Map<UUID, Music> searchMusics(String name) {
        return artists.values().stream()
                .flatMap(artist -> artist.getTracks().values().stream())
                .filter(music -> music.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toMap(
                        Music::getMid,
                        Music::clone,
                        (existing, replacement) -> existing));
    }

    public Map<UUID, Music> getArtistsSongs(){
        HashMap<UUID, Music> musics = new HashMap<>();
        for (Artist  artist : this.artists.values()){
            for (Music music : artist.getTracks().values()){
                musics.put(music.getMid(), music.clone());
            }
        }
        return musics;
    }

    public Map<UUID, Album> searchAlbuns(String name){
        HashMap<UUID, Album> albums = new HashMap<>();
        for (Artist  artist : this.artists.values()){
            for (Album album : artist.getAlbums().values()){
                album.setCreator(artist.getUsername());
                if (album.getName().toLowerCase().contains(name.toLowerCase())){
                    albums.put(album.getAlbumId(), album);
                }
            }
        }
        return albums;
    }

    public Playlist generatePlaylist(User user, Map<Music, Double> algorithm, int maxSongs, int maximumTime, boolean explicitMusics) {
        if (algorithm == null || algorithm.isEmpty()) return null;

        Playlist generatedPlaylist = new PremiumPlaylist("Generated Playlist", user.getUsername());
        List<Music> sortedSongs = algorithm.entrySet().stream()
                .sorted(Map.Entry.<Music, Double>comparingByValue().reversed())
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        int totalTime = 0;
        int addedSongs = 0;

        for (Music music : sortedSongs) {
            if (canAddMusic(music, explicitMusics, addedSongs, maxSongs, totalTime, maximumTime)) {
                generatedPlaylist.addMusic(music);
                totalTime += music.getDuration();
                addedSongs++;
            }
            if (shouldStop(addedSongs, maxSongs, totalTime, maximumTime)) break;
        }

        if (addedSongs < maxSongs || totalTime < maximumTime) {
            Map<String, Artist> foundArtists = new HashMap<>();

            for (Music music : sortedSongs) {
                Artist artist = foundArtists.computeIfAbsent(
                        music.getArtist(),
                        name -> searchArtist(name, music.getMid())
                );

                if (artist != null) {
                    for (Music artistMusic : artist.getTracks().values()) {
                        if (canAddMusic(artistMusic, explicitMusics, addedSongs, maxSongs, totalTime, maximumTime) &&
                                !generatedPlaylist.getTracks().contains(artistMusic)) {

                            generatedPlaylist.addMusic(artistMusic);
                            totalTime += artistMusic.getDuration();
                            addedSongs++;
                        }
                        if (shouldStop(addedSongs, maxSongs, totalTime, maximumTime)) break;
                    }
                }
                if (shouldStop(addedSongs, maxSongs, totalTime, maximumTime)) break;
            }
        }

        displayGeneratedPlaylist(generatedPlaylist);

        return generatedPlaylist.getTracks().isEmpty() ? null : generatedPlaylist;
    }

    private boolean canAddMusic(Music music, boolean explicitOnly,
                                int added, int max, int time, int maxTime) {
        return (!explicitOnly || music instanceof ExplicitMusic) &&
                added < max &&
                (time + music.getDuration()) <= maxTime;
    }

    private boolean shouldStop(int added, int max, int time, int maxTime) {
        return added >= max || time >= maxTime;
    }

    private void displayGeneratedPlaylist(Playlist generatedPlaylist) {

        final int boxWidth = 50;
        String border = "╭" + "─".repeat(boxWidth - 2) + "╮";
        String divider = "├" + "─".repeat(boxWidth - 2) + "┤";
        String bottom = "╰" + "─".repeat(boxWidth - 2) + "╯";

        System.out.println(border);
        System.out.printf("│ %-57s │\n", "🌟" + ConsoleColors.CYAN + " GENERATED PLAYLIST " + ConsoleColors.RESET);
        System.out.println(divider);

        if (generatedPlaylist == null || generatedPlaylist.getTracks().isEmpty()) {
            System.out.printf("│ %-57s │\n", ConsoleColors.RED + "no songs in the generated playlist" + ConsoleColors.RESET);
        } else {
            System.out.printf("│ %-57s │\n", ConsoleColors.BLUE + "Name: " + ConsoleColors.RESET + generatedPlaylist.getName());
            System.out.printf("│ %-57s │\n", ConsoleColors.BLUE + "Owner: " + ConsoleColors.RESET + generatedPlaylist.getOwner());
            System.out.printf("│ %-57s │\n", ConsoleColors.BLUE + "Total songs: " + ConsoleColors.RESET + generatedPlaylist.getTracks().size());

            int totalSeconds = generatedPlaylist.getTracks().stream()
                    .mapToInt(Music::getDuration)
                    .sum();
            String duration = String.format("%d:%02d", totalSeconds / 60, totalSeconds % 60);
            System.out.printf("│ %-57s │\n", ConsoleColors.BLUE + "Total duration: " + ConsoleColors.RESET + duration + " mins");
            System.out.println(divider);

            System.out.printf("│ %-57s │\n", ConsoleColors.YELLOW + "TRACK LIST:" + ConsoleColors.RESET);
            for (int i = 0; i < generatedPlaylist.getTracks().size(); i++) {
                Music music = generatedPlaylist.getTracks().get(i);
                String trackLine = String.format("%2d. %s - %s",
                        i + 1,
                        ConsoleColors.ORANGE + music.getName() + ConsoleColors.RESET,
                        music.getArtist());
                System.out.printf("│ %-61s │\n", trackLine);
            }
        }

        System.out.println(bottom);
    }
}
