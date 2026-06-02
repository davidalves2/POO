package spotifum.users;

import java.util.UUID;

public interface UserInterface {
    UUID getUid();
    String getUsername();
    String getEmail();
    String getAddress();
    SubscriptionPlans getUserPlan();

    void setUserPlan(SubscriptionPlans userPlan);
    void setUsername(String username);
    void setEmail(String email);
    void setAddress(String address);

    String toString();
}
