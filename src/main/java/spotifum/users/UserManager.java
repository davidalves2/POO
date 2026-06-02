package spotifum.users;

import spotifum.exceptions.*;
import spotifum.playlists.*;
import spotifum.utils.ConsoleColors;

import java.io.Serializable;
import java.util.*;

public class UserManager implements Serializable {
    private Map<String, User> users;

    public UserManager() {
        this.users = new HashMap<>();
    }

    public Map<String, User> getUsers(){
        return new HashMap<>(this.users);
    }

    public User createUser(String email, String username) {
        return new FreeUser(email, username);
    }

    public void insertUser(User user) throws EntityAlreadyExistsException {
        String email = user.getEmail().toLowerCase();

        if (users.containsKey(email)) {
            throw new EntityAlreadyExistsException("user with email \"" + email + "\" already exists!");
        }

        this.users.put(email, user);
    }

    public void updateUser(User user) throws EntityNotFoundException {
        String email = user.getEmail().toLowerCase();
        User u = users.get(email);

        if (u==null) throw new EntityNotFoundException("[app-log] user with email: " + email + " does not exist!");

        this.users.put(email, user);
    }

    public void removeUser(String email) throws EntityNotFoundException {
        if (!this.users.containsKey(email)) {
            throw new EntityNotFoundException("[app-log] user with email \"" + email + "\" does not exist!");
        }
        this.users.remove(email);
    }

    public void getAllUsers() {

        final int boxWidth = 100;
        String title = ConsoleColors.CYAN + "👥 ALL REGISTERED USERS" + ConsoleColors.RESET;
        String borderTop = "╭" + "─".repeat(boxWidth - 2) + "╮";
        String borderMiddle = "├" + "─".repeat(boxWidth - 2) + "┤";
        String borderBottom = "╰" + "─".repeat(boxWidth - 2) + "╯";

        System.out.println(borderTop);
        System.out.printf("│  %-106s │\n", title);
        System.out.println(borderMiddle);

        if (this.users.isEmpty()) {
            System.out.printf("│  %-106s │\n", ConsoleColors.RED + "no users found" + ConsoleColors.RESET);
        } else {
            for (User user : this.users.values()) {
                String email = user.getEmail();
                String username = user.getUsername();
                SubscriptionPlans plan = user.getUserPlan();
                String line = "• " + email + " | " + ConsoleColors.ORANGE + username + ConsoleColors.RESET + " | Plan: " + plan.toString() + " | Address: " + ConsoleColors.ORANGE + user.getAddress() + ConsoleColors.RESET;
                System.out.printf("│  %-125s │\n", line);
            }
        }

        System.out.println(borderBottom);
    }

    public void updateUserEmail(User user, String newEmail, String oldEmail) {
        if (users.remove(oldEmail)==null);
        this.users.put(newEmail, user);
    }

    public boolean existUserWithEmail(String email) {
        return this.users.containsKey(email.toLowerCase());
    }

    public User getUser(String email) throws EntityNotFoundException {
        User u = this.users.get(email.toLowerCase());

        if (u == null) {
            throw new EntityNotFoundException(email);
        }

        return u;
    }

    public Map<UUID, Playlist> getPublicPlaylists() {
        HashMap<UUID, Playlist> playlists = new HashMap<>();
        for (User user: this.users.values()) {
                for (Playlist p : user.getPlaylists().values()) {
                    p.setOwner(user.getUsername());
                    if (p.isPublic()) playlists.put(p.getId(), p);
                }
        }
        return Collections.unmodifiableMap(playlists);
    }

    public Map<UUID, Playlist> getPublicPlaylists(User currentUser, String playlistName) {
        HashMap<UUID, Playlist> playlists = new HashMap<>();
        for (User user: this.users.values()) {
            if (!user.equals(currentUser)) {
                for (Playlist p : user.getPlaylists().values()) {
                    p.setOwner(user.getUsername());
                    if (p.isPublic() && p.getName().contains(playlistName)) playlists.put(p.getId(), p);
                }
            }
        }
        return Collections.unmodifiableMap(playlists);
    }

    public Map<User, List<Playlist>> getUsersPlaylists(){
        HashMap<User, List<Playlist>> playlists = new HashMap<>();
        for (User user: this.users.values()) {
            List<Playlist> playlistsList = new ArrayList<>();
            for (Playlist p: user.getPlaylists().values()) {
                playlistsList.add(p);
            }
            playlists.put(user, playlistsList);
        }
        return playlists;
    }
}
