package com.SplitWise.Splitwise.Model.expense;

import com.SplitWise.Splitwise.Model.User;
import com.SplitWise.Splitwise.Model.split.EqualSplit;
import com.SplitWise.Splitwise.Model.split.Split;

import java.util.List;

public class EqualExpense extends Expense{

    public EqualExpense(double amount, User expensePaidBy, List<Split> splits, ExpenseData expenseData) {
        super(amount, expensePaidBy, splits, expenseData);
    }

    @Override
    public boolean validate() {
        for(Split split: getSplits()){
            if(!(split instanceof EqualSplit)) return false;
        }
        return true;
    }
}
