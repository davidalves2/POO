package spotifum.users;

import java.io.Serializable;

public enum SubscriptionPlans implements Serializable {
    Free(0),
    PremiumBase(5),
    PremiumTop(10);

    private final double price;

    SubscriptionPlans(double price){
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String toString() {
        return name().toLowerCase();
    }

    public boolean equals(){
        return this.name().equals(this.toString());
    }
}


