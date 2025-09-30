package com.SplitWise.Splitwise.Model.expense;

import com.SplitWise.Splitwise.Model.User;
import com.SplitWise.Splitwise.Model.split.ExartSplit;
import com.SplitWise.Splitwise.Model.split.Split;

import java.util.List;

public class ExertExpense extends Expense{

    public ExertExpense(double amount, User expensePaidBy, List<Split> splits, ExpenseData expenseData) {
        super(amount, expensePaidBy, splits, expenseData);
    }

    @Override
    public boolean validate() {
        double totalAmount = getAmount();
        double totalSplitAmont = 0;
        for(Split split :  getSplits()){
            if(!(split instanceof ExartSplit)) return false;
            ExartSplit exartSplit = (ExartSplit) split;
            totalSplitAmont +=exartSplit.getAmount();
        }
        return totalAmount == totalSplitAmont;
    }
}
