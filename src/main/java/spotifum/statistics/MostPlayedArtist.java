package spotifum.statistics;

import java.io.Serializable;
import java.util.*;

import spotifum.musics.*;
import spotifum.utils.ConsoleColors;

public class MostPlayedArtist implements Serializable {
    private final Map<Artist, Integer> playedartists;

    public MostPlayedArtist() {
        this.playedartists = new HashMap<>();
    }

    public void recordPlay(Artist artist) {
        playedartists.put(artist, playedartists.getOrDefault(artist, 0) + 1);
    }

    public void getMostPlayedArtist() {
        final int boxWidth = 50;

        try {
            List<Map.Entry<Artist, Integer>> sortedEntries = new ArrayList<>(playedartists.entrySet());
            sortedEntries.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

            String border = "╭" + "─".repeat(boxWidth-2) + "╮";
            String divider = "├" + "─".repeat(boxWidth-2) + "┤";
            String bottom = "╰" + "─".repeat(boxWidth-2) + "╯";

            System.out.println(border);
            System.out.println(String.format("│ %-"+(boxWidth+6)+"s │",
                    ConsoleColors.CYAN + "⭐ MOST PLAYED ARTIST" + ConsoleColors.RESET));
            System.out.println(divider);

            if (sortedEntries.isEmpty()) {
                System.out.println(String.format("│ %-"+(boxWidth+7)+"s │",
                        ConsoleColors.RED + "no artists played yet" + ConsoleColors.RESET));
            } else {
                Artist topArtist = sortedEntries.get(0).getKey();
                int playCount = sortedEntries.get(0).getValue();

                System.out.println(String.format("│ %-"+(boxWidth+11)+"s │",
                        "• " + ConsoleColors.ORANGE + topArtist.getUsername() + ConsoleColors.RESET));
                System.out.println(divider);
                System.out.println(String.format("│ %-"+(boxWidth+7)+"s │",
                        ConsoleColors.BLUE + "Total plays: " + ConsoleColors.RESET + playCount));
            }

            System.out.println(bottom);

        } catch (Exception e) {
            System.out.println("╭────────────────────────────────────────────────╮");
            System.out.println(String.format("│ %-"+(boxWidth-4)+"s │",
                    "Error: " + e.getMessage()));
            System.out.println("╰────────────────────────────────────────────────╯");
        }
    }
}
