package com.SplitWise.Splitwise.Services;

import com.SplitWise.Splitwise.Model.ExpenseType;
import com.SplitWise.Splitwise.Model.expense.ExpenseData;
import com.SplitWise.Splitwise.Model.split.Split;
import com.SplitWise.Splitwise.Repo.ExpenseRepository;

import java.util.List;

public class SplitWiseService {
    ExpenseRepository expenseRepository;

    public SplitWiseService(ExpenseRepository expenseRepository){
        this.expenseRepository =expenseRepository;
    }

    public void addExpense(ExpenseType expenseType, double amount,
                           String expensePaidBy, List<Split> splits,
                           ExpenseData expenseData){
        expenseRepository.addExpense(expenseType,amount,expensePaidBy,splits,expenseData);
    }

    public  void showBalance(String userName){
        List<String> balances = expenseRepository.getBalance(userName);
        if(balances.isEmpty()){
            System.out.println("No balance");
        }
        else {
            for (String balance : balances){
                System.out.println(balance);
            }
        }
    }

    public  void showBalances(){
        List<String> balances = expenseRepository.getBalance();
        if (balances.isEmpty()){
            System.out.println("No balance");
        } else {
            for (String balance : balances){
                System.out.println(balance);
            }
        }
    }
}
