package spotifum.playlists;

import java.util.*;
import spotifum.musics.*;

public interface PlaylistInterface {
    UUID getId();
    String getName();
    void setName(String name);
    void setCurrentTrackIndex(int currentTrackIndex);


    void addMusic(Music music);
    void addAlbum(Album album);
    boolean removeMusic(Music music);
    boolean contains(Music music);
    List<Music> getTracks();
    int getTotalDuration();

    Music playCurrent();
    Music nextTrack();
    Music previousTrack();
    boolean canSkip();

    int getCurrentTrackIndex();
    boolean isEmpty();

    boolean equals(Object obj);
    Playlist clone();
}