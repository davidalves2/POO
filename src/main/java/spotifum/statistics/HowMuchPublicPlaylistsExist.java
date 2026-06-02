package spotifum.statistics;

import spotifum.playlists.Playlist;
import spotifum.playlists.RandomPlaylist;
import spotifum.users.User;
import spotifum.users.UserManager;
import spotifum.utils.ConsoleColors;

import java.io.Serializable;
import java.util.*;

public class HowMuchPublicPlaylistsExist implements Serializable {
    private Map<UUID, Playlist> publicplaylists;
    private List<RandomPlaylist> randomPlaylists;

    public HowMuchPublicPlaylistsExist() {
        this.publicplaylists = new HashMap<>();
    }

    public void setRandomPlaylists(List<RandomPlaylist> randomPlaylists) {
        this.randomPlaylists = randomPlaylists;
    }

    public void setPublicplaylists(Map<UUID, Playlist> publicplaylists) {
        this.publicplaylists = publicplaylists;
    }

    public void displayPublicPlaylists() {

        final int boxWidth = 60;
        String border = "╭" + "─".repeat(boxWidth - 2) + "╮";
        String divider = "├" + "─".repeat(boxWidth - 2) + "┤";
        String bottom = "╰" + "─".repeat(boxWidth - 2) + "╯";

        System.out.println(border);
        System.out.printf("│ %-67s │\n", ConsoleColors.CYAN + "HOW MANY PUBLIC PLAYLISTS EXIST" + ConsoleColors.RESET);
        System.out.println(divider);

        int total = publicplaylists.size() +  randomPlaylists.size();
        System.out.printf("│ %-67s │\n", ConsoleColors.GREEN + "Total: " + ConsoleColors.RESET + total);
        System.out.println(divider);

        if (total == 0) {
            System.out.printf("│ %-67s │\n", ConsoleColors.RED + "no public playlists found" + ConsoleColors.RESET);
        } else {
            System.out.printf("│ %-67s │\n", ConsoleColors.YELLOW + "SpotifUM Random Playlists:" + ConsoleColors.RESET);
            randomPlaylists.forEach(randomPlaylist -> {
                System.out.printf("│ • %-69s │\n", ConsoleColors.ORANGE + randomPlaylist.getName() + ConsoleColors.RESET + " - " + randomPlaylist.getOwner());
            });
                System.out.println(divider);
                System.out.printf("│ %-67s │\n", ConsoleColors.BLUE + "Public User Playlists:" + ConsoleColors.RESET);
            if (publicplaylists.size() > 0) {
                publicplaylists.values().forEach(playlist -> {
                    System.out.printf("│ • %-69s │\n", ConsoleColors.ORANGE + playlist.getName() + ConsoleColors.RESET + " - " + playlist.getOwner());
                });
            }
            else System.out.printf("│ %-67s │\n", ConsoleColors.RED + "no user public playlists found" + ConsoleColors.RESET);
        }

        System.out.println(bottom);
    }
}
