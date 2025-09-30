package com.SplitWise.Splitwise.Model.split;

import com.SplitWise.Splitwise.Model.User;

public class ExartSplit extends Split{
    public ExartSplit(User user, double amount){
        super(user);
        this.amount = amount;
    }
}
