package spotifum.playlists;

import spotifum.musics.Music;

import java.util.*;

public class RandomPlaylist extends Playlist{
    public RandomPlaylist() {
        super();
    }

    public RandomPlaylist(Playlist playlist) {
        super(playlist);
    }

    public RandomPlaylist(Map<UUID, Music> musics) {
        super();
        List<Music> shuffledMusics = new ArrayList<>(musics.values());
        Collections.shuffle(shuffledMusics);
        for (Music m : shuffledMusics) {
            this.addMusic(m);
        }
    }

    public Music nextTrack() {
        System.out.println("[app-log] buy premium to use this feature!");
        return null;
    }

    public Music previousTrack() {
        System.out.println("[app-log] buy premium to use this feature!");
        return null;
    }

    public boolean canSkip(){
        return false;
    }

    public RandomPlaylist clone(){
        return new RandomPlaylist(this);
    }
}
