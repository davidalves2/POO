package spotifum.statistics;

import java.io.Console;
import java.io.Serializable;
import java.util.*;

import spotifum.musics.*;
import spotifum.utils.ConsoleColors;

public class MostPlayedMusic implements Serializable {
    private final Map<Music, Integer> playedtracks;

    public MostPlayedMusic() {
        this.playedtracks = new HashMap<>();
    }

    public void recordPlay(Music music) {
        playedtracks.put(music, playedtracks.getOrDefault(music, 0) + 1);
    }

    public void getMostPlayedMusic() {
        final int boxWidth = 50;

        try {
            List<Map.Entry<Music, Integer>> sortedEntries = new ArrayList<>(playedtracks.entrySet());
            sortedEntries.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));

            String border = "╭" + "─".repeat(boxWidth-2) + "╮";
            String divider = "├" + "─".repeat(boxWidth-2) + "┤";
            String bottom = "╰" + "─".repeat(boxWidth-2) + "╯";

            System.out.println(border);
            System.out.println(String.format("│ %-"+(boxWidth+6)+"s │",
                    ConsoleColors.CYAN + "⭐ MOST PLAYED TRACK" + ConsoleColors.RESET));
            System.out.println(divider);

            if (sortedEntries.isEmpty()) {
                System.out.println(String.format("│ %-"+(boxWidth+7)+"s │",
                        ConsoleColors.RED + "no tracks played yet" + ConsoleColors.RESET));
            } else {
                Music mostPlayed = sortedEntries.get(0).getKey();
                int playCount = sortedEntries.get(0).getValue();

                System.out.println(String.format("│ %-"+(boxWidth-4)+"s │",
                        "• " + mostPlayed.getName()));
                System.out.println(String.format("│ %-"+(boxWidth+11)+"s │",
                        "  by " + ConsoleColors.ORANGE + mostPlayed.getArtist() + ConsoleColors.RESET));
                System.out.println(divider);
                System.out.println(String.format("│ %-"+(boxWidth+7)+"s │",
                        ConsoleColors.BLUE + "Plays: " + ConsoleColors.RESET + playCount));
            }

            System.out.println(bottom);

        } catch (Exception e) {
            System.out.println("╭────────────────────────────────────────────────╮");
            System.out.println(String.format("│ %-"+(boxWidth-4)+"s │",
                    "error: " + e.getMessage()));
            System.out.println("╰────────────────────────────────────────────────╯");
        }
    }
}
