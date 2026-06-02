package spotifum.statistics;

import spotifum.users.User;

import java.io.Serializable;
import java.util.*;

import spotifum.musics.*;
import spotifum.utils.ConsoleColors;

public class MostPlayedGenres implements Serializable {
    private final Map<String, Integer> playedgenres;

    public MostPlayedGenres() {
        playedgenres = new HashMap<>();
    }

    public void recordPlay(Music music) {
        playedgenres.put(music.getGenre(), playedgenres.getOrDefault(music.getGenre(), 0) + 1);
    }

    public void displayMostPlayedGenres() {

        final int boxWidth = 40;
        String border = "╭" + "─".repeat(boxWidth - 2) + "╮";
        String bottom = "╰" + "─".repeat(boxWidth - 2) + "╯";

        System.out.println(border);
        System.out.printf("│ %-47s │\n", "🎵" + ConsoleColors.CYAN + " MOST PLAYED GENRES" + ConsoleColors.RESET);
        System.out.println("├" + "─".repeat(boxWidth - 2) + "┤");

        if (playedgenres.isEmpty()) {
            System.out.printf("│ %-47s │\n", ConsoleColors.RED + "no genres recorded" + ConsoleColors.RESET);
        } else {
            List<Map.Entry<String, Integer>> topGenres = playedgenres.entrySet().stream()
                    .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                    .limit(3)
                    .toList();

            String[] medals = {"🥇", "🥈", "🥉"};

            for (int i = 0; i < topGenres.size(); i++) {
                Map.Entry<String, Integer> entry = topGenres.get(i);
                String genre = entry.getKey();
                int plays = entry.getValue();

                System.out.printf("│ %-62s │\n",
                        medals[i] + " " + ConsoleColors.YELLOW + genre + ConsoleColors.RESET +
                                " | " + ConsoleColors.ORANGE + "Plays: " + ConsoleColors.RESET + plays);
            }
        }

        System.out.println(bottom);
    }
}
