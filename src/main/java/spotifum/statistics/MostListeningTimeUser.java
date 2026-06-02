package spotifum.statistics;

import spotifum.users.*;
import spotifum.utils.ConsoleColors;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.*;

public class MostListeningTimeUser implements Serializable {
    private final Map<User, Map<LocalDate, Integer>> history;

    public MostListeningTimeUser() {
        history = new HashMap<>();
    }

    public void removeUser(User user) {
        if (user == null || user.getEmail() == null) return;
        history.keySet().removeIf(u ->
                u != null &&
                        user.getEmail().equals(u.getEmail())
        );
    }

    public void recordPlay(User user, LocalDate date) {
        Map<LocalDate, Integer> userHistory = history.computeIfAbsent(user, k -> new HashMap<>());

        userHistory.merge(date, 1, Integer::sum);
    }

    public void displayTopUser(LocalDate initialDate, LocalDate finalDate) {

        final int boxWidth = 50;
        String border = "╭" + "─".repeat(boxWidth - 2) + "╮";
        String divider = "├" + "─".repeat(boxWidth - 2) + "┤";
        String bottom = "╰" + "─".repeat(boxWidth - 2) + "╯";

        System.out.println(border);
        System.out.printf("│ %-57s │\n", "🏆" + ConsoleColors.CYAN +" TOP USER BETWEEN " + initialDate + " AND " + finalDate + ConsoleColors.RESET);
        System.out.println(divider);

        Optional<Map.Entry<User, Integer>> topEntry = history.entrySet().stream()
                .map(entry -> {
                    int totalPlays = entry.getValue().entrySet().stream()
                            .filter(dateEntry -> !dateEntry.getKey().isBefore(initialDate))
                            .filter(dateEntry -> !dateEntry.getKey().isAfter(finalDate))
                            .mapToInt(Map.Entry::getValue)
                            .sum();
                    return Map.entry(entry.getKey(), totalPlays);
                })
                .filter(entry -> entry.getValue() > 0)
                .max(Map.Entry.comparingByValue());

        if (topEntry.isPresent()) {
            User topUser = topEntry.get().getKey();
            int totalPlays = topEntry.get().getValue();
            System.out.printf("│ %-61s │\n", "• " + ConsoleColors.ORANGE + topUser.getUsername() + ConsoleColors.RESET);
            System.out.printf("│ %-57s │\n", ConsoleColors.BLUE + "  Total Plays: " + ConsoleColors.RESET + totalPlays);
        } else {
            System.out.printf("│ %-57s │\n", ConsoleColors.RED + "no plays recorded in this period" + ConsoleColors.RESET);
        }

        System.out.println(bottom);
    }

    public void displayTopUser() {

        final int boxWidth = 50;
        String border = "╭" + "─".repeat(boxWidth-2) + "╮";
        String divider = "├" + "─".repeat(boxWidth-2) + "┤";
        String bottom = "╰" + "─".repeat(boxWidth-2) + "╯";

        System.out.println(border);
        System.out.printf("│ %-57s │\n", ConsoleColors.CYAN + "🏆 ALL-TIME TOP USER" + ConsoleColors.RESET);
        System.out.println(divider);

        Optional<Map.Entry<User, Integer>> topEntry = history.entrySet().stream()
                .map(entry -> Map.entry(
                        entry.getKey(),
                        entry.getValue().values().stream().mapToInt(Integer::intValue).sum()
                ))
                .max(Map.Entry.comparingByValue());

        if (topEntry.isPresent()) {
            User topUser = topEntry.get().getKey();
            int totalPlays = topEntry.get().getValue();
            System.out.printf("│ %-61s │\n", "• " + ConsoleColors.ORANGE + topUser.getUsername() + ConsoleColors.RESET);
            System.out.printf("│ %-57s │\n", ConsoleColors.BLUE + "  Total Plays: " + ConsoleColors.RESET + totalPlays);
        } else {
            System.out.printf("│ %-57s │\n", ConsoleColors.RED + "no plays recorded yet" + ConsoleColors.RESET);
        }

        System.out.println(bottom);
    }
}