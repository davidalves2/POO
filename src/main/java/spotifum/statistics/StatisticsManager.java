package spotifum.statistics;

import spotifum.musics.*;
import spotifum.playlists.Playlist;
import spotifum.playlists.RandomPlaylist;
import spotifum.users.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.*;

public class StatisticsManager implements Serializable {
    private UserManager userManager;
    private ArtistManager artistManager;
    private MostPlayedMusic mostPlayedMusic;
    private MostPlayedArtist mostPlayedArtist;
    private MostListeningTimeUser mostListeningTime;
    private UserLeaderBoard userLeaderBoard;
    private MostPlayedGenres mostPlayedGenres;
    private HowMuchPublicPlaylistsExist howMuchPublicPlaylistsExist;
    private WhoHaveMostPlaylists whoHaveMostPlaylists;

    public StatisticsManager(UserManager usermanager, ArtistManager artistmanager) {
        this.userManager = usermanager;
        this.artistManager = artistmanager;
        this.mostPlayedMusic = new MostPlayedMusic();
        this.mostPlayedArtist = new MostPlayedArtist();
        this.mostListeningTime = new MostListeningTimeUser();
        this.userLeaderBoard = new UserLeaderBoard();
        this.mostPlayedGenres = new MostPlayedGenres();
        this.howMuchPublicPlaylistsExist = new HowMuchPublicPlaylistsExist();
        this.whoHaveMostPlaylists = new WhoHaveMostPlaylists();
    }

    public void removeUser(User user) {
        this.mostListeningTime.removeUser(user);
        this.userLeaderBoard.removeUser(user);
    }

    public void recordPlay(Music music) {
        if (music != null) {
            this.mostPlayedMusic.recordPlay(music);
            this.mostPlayedGenres.recordPlay(music);
        }
    }

    public void recordPlay(Artist artist) {
        if (artist != null) {
            this.mostPlayedArtist.recordPlay(artist);
        }
    }

    public void recordPlay(User user, LocalDate date) {
        if (user != null) {
            this.mostListeningTime.recordPlay(user, date);
        }
    }

    public void recordPlay(User user, Music music) {
        if (user != null) {
            this.userLeaderBoard.recordPlay(user, music);
        }
    }

    public void getMostPlayedMusic(){
        this.mostPlayedMusic.getMostPlayedMusic();
    }

    public void getMostPlayedArtist(){
        this.mostPlayedArtist.getMostPlayedArtist();
    }

    public void getMostListeningTime(){
        this.mostListeningTime.displayTopUser();
    }

    public void getMostListeningTime(LocalDate initialDate, LocalDate finalDate){
        this.mostListeningTime.displayTopUser(initialDate, finalDate);
    }

    public void getUserLeaderboard(){
        this.userLeaderBoard.displayTopUser();
    }

    public void getMostPlayedGenres(){
        this.mostPlayedGenres.displayMostPlayedGenres();
    }

    public void howMuchPublicPlaylistsExist(Map<UUID, Playlist> publicplaylists, List<RandomPlaylist> randomPlaylistList){
        this.howMuchPublicPlaylistsExist.setPublicplaylists(publicplaylists);
        this.howMuchPublicPlaylistsExist.setRandomPlaylists(randomPlaylistList);
        this.howMuchPublicPlaylistsExist.displayPublicPlaylists();
    }

    public void whoHaveMostPlaylists(Map<User, List<Playlist>> usersPlaylists){
        this.whoHaveMostPlaylists.setPlaylists(usersPlaylists);
        this.whoHaveMostPlaylists.displayWhoHaveMostPlaylists();
    }

    public Map<Music, Double> getUserHistory(User user){
        return this.userLeaderBoard.getUserHistory(user);
    }
}
