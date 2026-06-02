package spotifum.users;

public class PremiumBaseUser extends User {

    public PremiumBaseUser(){
        super();
        setUserPlan(SubscriptionPlans.PremiumBase);
    }
    public PremiumBaseUser(User user) {
        super(user);
        setUserPlan(SubscriptionPlans.PremiumBase);
    }

    public  PremiumBaseUser(PremiumBaseUser premiumBaseUser) {
        super(premiumBaseUser);
    }

    public PremiumBaseUser clone(){
        return new PremiumBaseUser(this);
    }
}
