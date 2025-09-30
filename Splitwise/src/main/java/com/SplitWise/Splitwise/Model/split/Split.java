package com.SplitWise.Splitwise.Model.split;

import com.SplitWise.Splitwise.Model.User;
import lombok.Getter;
import lombok.Setter;


public abstract class Split {
    private User user;
    double amount;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Split(User user) {
    }
}
