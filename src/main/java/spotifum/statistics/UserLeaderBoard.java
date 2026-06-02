package spotifum.statistics;

import java.io.Console;
import java.io.Serializable;
import java.util.*;

import spotifum.users.*;
import spotifum.musics.*;
import spotifum.utils.ConsoleColors;

public class UserLeaderBoard implements Serializable {
    private final Map<User, Map<Music, Double>> leaderboard;

    public UserLeaderBoard() {
        this.leaderboard = new HashMap<>();
    }

    public void removeUser(User user) {
        if (user == null || user.getEmail() == null) return;
        leaderboard.keySet().removeIf(u ->
                u != null &&
                        user.getEmail().equals(u.getEmail())
        );
    }

    public Map<Music, Double> getUserHistory(User user){
        return leaderboard.get(user);
    }

    public void recordPlay(User user, Music music) {
        Map<Music, Double> userMusicPoints = leaderboard.computeIfAbsent(user, k -> new HashMap<>());

        double pointsToAdd = 0;

        if (user instanceof FreeUser) {
            double currentPoints = userMusicPoints.getOrDefault(music, 0.0);
            if (currentPoints == 0) {
                pointsToAdd = 5;
            } else {
                pointsToAdd = currentPoints * 0.025;
            }
        }
        else if (user instanceof PremiumBaseUser) {
            double currentPoints = userMusicPoints.getOrDefault(music, 0.0);
            if (currentPoints == 0) {
                pointsToAdd = 10;
            } else {
                pointsToAdd = currentPoints * 0.025;
            }
        }
        else if (user instanceof PremiumTopUser) {
            double currentPoints = userMusicPoints.getOrDefault(music, 0.0);
            if (currentPoints == 0) {
                pointsToAdd = 100;
            } else {
                pointsToAdd = currentPoints * 0.025;
            }
        }

        userMusicPoints.put(music, userMusicPoints.getOrDefault(music, 0.0) + pointsToAdd);
    }

    public void displayTopUser() {

        final int boxWidth = 50;
        String border = "╭" + "─".repeat(boxWidth - 2) + "╮";
        String divider = "├" + "─".repeat(boxWidth - 2) + "┤";
        String bottom = "╰" + "─".repeat(boxWidth - 2) + "╯";

        System.out.println(border);
        System.out.printf("│ %-57s │\n", "🏆" + ConsoleColors.CYAN + " USER WITH MOST POINTS" + ConsoleColors.RESET);
        System.out.println(divider);

        Optional<Map.Entry<User, Double>> topEntry = leaderboard.entrySet().stream()
                .map(entry -> {
                    double totalPoints = entry.getValue().values().stream()
                            .mapToDouble(Double::doubleValue)
                            .sum();
                    return Map.entry(entry.getKey(), totalPoints);
                })
                .filter(entry -> entry.getValue() > 0)
                .max(Map.Entry.comparingByValue());

        if (topEntry.isPresent()) {
            User topUser = topEntry.get().getKey();
            double totalPoints = topEntry.get().getValue();

            System.out.printf("│ %-61s │\n", "• " + ConsoleColors.ORANGE + topUser.getUsername() + ConsoleColors.RESET);
            System.out.printf("│ %-57s │\n", ConsoleColors.BLUE + "  Plan: " + ConsoleColors.RESET + topUser.getUserPlan().toString());
            System.out.printf("│ %-57s │\n", ConsoleColors.GREY + "  Total Points: " + ConsoleColors.RESET + String.format("%.2f", totalPoints));
        } else {
            System.out.printf("│ %-57s │\n", ConsoleColors.RED + "no plays recorded" + ConsoleColors.RESET);
        }

        System.out.println(bottom);
    }
}