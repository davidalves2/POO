package spotifum.playlists;

import java.io.Serializable;
import java.util.*;
import spotifum.musics.*;

public class PremiumPlaylist extends Playlist {
    protected boolean shuffleMode;
    protected final List<Integer> navigationHistory;
    private Random random;

    public PremiumPlaylist(String name, String owner) {
        super(name, owner);
        this.shuffleMode = false;
        this.navigationHistory = new ArrayList<>();
        this.random = new Random();
    }

    public PremiumPlaylist(PremiumPlaylist premiumPlaylist, String owner) {
        super(premiumPlaylist.getName(), owner);
        this.shuffleMode = premiumPlaylist.isShuffleModeActive();
        this.random = new Random();
        this.navigationHistory = new ArrayList<>(premiumPlaylist.getNavigationHistory());
    }

    public boolean canSkip(){
        return true;
    }

    public Music previousTrack() {
        if (getTracks().isEmpty()) {
            System.out.println("[app] empty playlist");
            return null;
        }

        if (navigationHistory.isEmpty()) {
            return playCurrent();
        }

        setCurrentTrackIndex(navigationHistory.remove(navigationHistory.size() - 1));
        return playCurrent();
    }

    public Music nextTrack() {
        List<Music> tracks = getTracks();
        if (tracks.isEmpty()) {
            System.out.println("[app] empty playlist");
            return null;
        }

        recordNavigation();

        if (getTracks().size() == 1) {
            return playCurrent();
        }

        if (shuffleMode) {
            int newIndex;
            do {
                newIndex = random.nextInt(tracks.size());
            } while (tracks.size() > 1 && newIndex == getCurrentTrackIndex());

            setCurrentTrackIndex(newIndex);
        } else {
            int newIndex = (getCurrentTrackIndex() + 1) % tracks.size();
            setCurrentTrackIndex(newIndex);
        }

        return playCurrent();
    }

    public Music jumpToTrack(int index) {
        if (index < 0 || index >= getTracks().size()) {
            System.out.println("[app] invalid track index");
            return null;
        }
        recordNavigation();
        setCurrentTrackIndex(index);
        return playCurrent();
    }

    public void setShuffleMode(boolean shuffleMode) {
        this.shuffleMode = shuffleMode;
    }

    public boolean isShuffleModeActive() {
        return this.shuffleMode;
    }

    public List<Integer> getNavigationHistory() {
        return new ArrayList<>(this.navigationHistory);
    }

    public void clearHistory() {
        this.navigationHistory.clear();
    }

    protected void recordNavigation(){
        navigationHistory.add(getCurrentTrackIndex());
    }

    public PremiumPlaylist clone(){
        return new PremiumPlaylist(this,  getOwner());
    }
}