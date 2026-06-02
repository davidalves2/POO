package spotifum.users;

import java.io.Serializable;
import spotifum.playlists.*;
import java.util.*;
import java.util.stream.Collectors;

public abstract class User implements Serializable, UserInterface {
    private final UUID uid;
    private String email;
    private String username;
    private String address;
    private SubscriptionPlans userPlan;
    private Map<UUID, Playlist> playlists;

    public User() {
        this.uid = UUID.randomUUID();
        this.email="";
        this.username="";
        this.address="";
        this.userPlan=SubscriptionPlans.Free;
        this.playlists=new HashMap<>();
    }

    public User(String email, String username) {
        this.uid = UUID.randomUUID();
        this.email=email;
        this.username=username;
        this.address="124st av. mars";
        this.userPlan=SubscriptionPlans.Free;
        this.playlists=new HashMap<>();
    }

    public User(User user){
        this.uid=user.getUid();
        this.email=user.getEmail();
        this.address=user.getAddress();
        this.username=user.getUsername();
        this.userPlan=user.getUserPlan();
        this.playlists=user.getPlaylists();
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPlaylists(Map<UUID, Playlist> playlists) {
        this.playlists = playlists;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setAddress(String adress) {
        this.address = adress;
    }

    public void setUserPlan(SubscriptionPlans userPlan) {
        this.userPlan = userPlan;
    }

    public UUID getUid() {
        return uid;
    }

    public String getEmail() {
        return email;
    }

    public void createPlaylist(Playlist playlist){
        this.playlists.put(playlist.getId(), playlist);
    }

    public void updatePlaylist(Playlist playlist){
        if (this.playlists.containsKey(playlist.getId())) {
            this.playlists.put(playlist.getId(), playlist);
        }
    }

    public Map<UUID, Playlist> getPlaylists() {
        return playlists.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    public String getAddress() {
        return address;
    }

    public SubscriptionPlans getUserPlan(){
        return this.userPlan;
    }

    public String getUsername() {
        return username;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int boxWidth = 50;
        int contentWidth = boxWidth - 4;

        // Header
        sb.append("╭────────────────────────────────────────────────╮\n");
        sb.append(String.format("│  \uD83D\uDC64 %-43s│\n", "User: " + this.username));
        sb.append(String.format("│  ✉️ %-43s│\n", "Email: " + this.email));
        sb.append(String.format("│  \uD83C\uDFE0 %-43s│\n", "Address: " + this.address));
        sb.append(String.format("│  \uD83D\uDCB3 %-43s│\n", "Plan: " + this.userPlan));
        sb.append("├────────────────────────────────────────────────┤\n");

        String playlistsStr = this.playlists.values().stream()
                .map(Playlist::getName)
                .collect(Collectors.joining(", "));

        if (!playlists.isEmpty()) {
            sb.append(String.format("│  \uD83C\uDFB5 Playlists:%-33s│\n", ""));
            playlists.values().stream()
                    .map(Playlist::getName)
                    .forEach(playlist -> sb.append(String.format("│  • %-44s│\n", playlist)));
        } else {
            sb.append(String.format("│  \uD83C\uDFB5 %-43s│\n", "No playlists"));
        }

        sb.append("╰────────────────────────────────────────────────╯");

        return sb.toString();
    }

    public abstract User clone();
}
