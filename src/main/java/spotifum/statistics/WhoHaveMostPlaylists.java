package spotifum.statistics;

import spotifum.playlists.Playlist;
import spotifum.users.User;
import spotifum.utils.ConsoleColors;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WhoHaveMostPlaylists implements Serializable {
    private Map<User, List<Playlist>> playlists;

    public WhoHaveMostPlaylists() {
        this.playlists = new HashMap<>();
    }

    public void setPlaylists(Map<User, List<Playlist>> playlists) {
        this.playlists = playlists;
    }

    public void displayWhoHaveMostPlaylists() {

        final int boxWidth = 50;
        String border = "╭" + "─".repeat(boxWidth - 2) + "╮";
        String divider = "├" + "─".repeat(boxWidth - 2) + "┤";
        String bottom = "╰" + "─".repeat(boxWidth - 2) + "╯";

        System.out.println(border);
        System.out.printf("│ %-57s │\n", "📊" + ConsoleColors.CYAN + " TOP PLAYLIST CREATORS" + ConsoleColors.RESET);
        System.out.println(divider);

        if (playlists.isEmpty()) {
            System.out.printf("│ %-57s │\n", ConsoleColors.RED + "no playlists found" + ConsoleColors.RESET);
        } else {
            playlists.entrySet().stream()
                    .sorted((e1, e2) -> Integer.compare(e2.getValue().size(), e1.getValue().size()))
                    .limit(3)
                    .forEachOrdered(entry -> {
                        User user = entry.getKey();
                        int count = entry.getValue().size();
                        String medal = "";

                        if (entry == playlists.entrySet().stream().findFirst().orElse(null)) {
                            medal = "🥇 ";
                        } else if (entry == playlists.entrySet().stream().skip(1).findFirst().orElse(null)) {
                            medal = "🥈 ";
                        } else {
                            medal = "🥉 ";
                        }

                        System.out.printf("│ %-61s │\n",
                                medal + ConsoleColors.ORANGE + user.getUsername() + ConsoleColors.RESET +
                                        " - " + count + " playlists");
                    });
        }

        System.out.println(bottom);
    }
}
