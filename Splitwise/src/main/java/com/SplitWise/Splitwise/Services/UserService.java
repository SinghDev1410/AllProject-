package com.SplitWise.Splitwise.Services;

import com.SplitWise.Splitwise.Model.User;
import com.SplitWise.Splitwise.Repo.ExpenseRepository;

public class UserService {
    ExpenseRepository expenseRepository;

    public UserService(ExpenseRepository expenseRepository){
        this.expenseRepository =expenseRepository;
    }

    public void addUser(User user){
        expenseRepository.addUser(user);
    }

    public User getUser(String userName){
        return expenseRepository.getUser(userName);
    }

}
