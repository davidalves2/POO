package spotifum.users;

public class PremiumTopUser extends PremiumBaseUser {
    public PremiumTopUser(){
        super();
        setUserPlan(SubscriptionPlans.PremiumTop);
    }

    public PremiumTopUser(User user) {
        super(user);
        setUserPlan(SubscriptionPlans.PremiumTop);
    }

    public PremiumTopUser clone(){
        PremiumTopUser premiumTopUser = (PremiumTopUser) super.clone();
        return new PremiumTopUser(premiumTopUser);
    }
}
