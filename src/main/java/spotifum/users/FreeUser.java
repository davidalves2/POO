package spotifum.users;

public class FreeUser extends User {

    public FreeUser() {
        super();
        setUserPlan(SubscriptionPlans.Free);
    }

    public FreeUser(User user) {
        super(user);
        setUserPlan(SubscriptionPlans.Free);
    }

    public FreeUser(String email, String username) {
        super(email,username);
        setUserPlan(SubscriptionPlans.Free);
    }

    public FreeUser clone(){
        return new FreeUser(this);
    }
}
