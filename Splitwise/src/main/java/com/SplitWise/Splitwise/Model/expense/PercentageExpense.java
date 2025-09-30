package com.SplitWise.Splitwise.Model.expense;

import com.SplitWise.Splitwise.Model.User;
import com.SplitWise.Splitwise.Model.split.PercentSplit;
import com.SplitWise.Splitwise.Model.split.Split;

import java.util.List;

public class PercentageExpense extends Expense{

    public PercentageExpense(double amount, User expensePaidBy, List<Split> splits, ExpenseData expenseData) {
        super(amount, expensePaidBy, splits, expenseData);
    }

    @Override
    public boolean validate() {

        double totalPercent = 100;
        double totalSplitPercent = 0;
        for(Split split : getSplits()){
            if (!(split instanceof PercentSplit)) return false;
            PercentSplit percentSplit = (PercentSplit) split;
            totalSplitPercent +=percentSplit.getPercent();
        }
        return totalPercent == totalSplitPercent;
    }
}
