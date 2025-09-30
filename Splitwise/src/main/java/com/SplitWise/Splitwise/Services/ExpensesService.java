package com.SplitWise.Splitwise.Services;

import com.SplitWise.Splitwise.Model.ExpenseType;
import com.SplitWise.Splitwise.Model.User;
import com.SplitWise.Splitwise.Model.expense.*;
import com.SplitWise.Splitwise.Model.split.PercentSplit;
import com.SplitWise.Splitwise.Model.split.Split;

import java.util.List;

public class ExpensesService {

    public static Expense createExpense(ExpenseType expenseType, double amount, User expensePaidBy,
                                        List<Split> splits, ExpenseData expenseData){
        switch (expenseType){
            case EXACT :
                return new ExertExpense(amount,expensePaidBy,splits,expenseData);

            case PERCENT:
                for(Split split : splits){
                    PercentSplit percentSplit = (PercentSplit) split;
                    split.setAmount((amount * percentSplit.getPercent())/ 100.0);
                }
                return new PercentageExpense(amount, expensePaidBy, splits, expenseData);


            case EQUAL:
                int totalSplits = splits.size();
                double splitAmount = ((double) Math.round(amount*100/totalSplits))/100.0;
                for(Split split : splits){
                    split.setAmount(splitAmount);
                }
                return new EqualExpense(amount, expensePaidBy, splits, expenseData);

            default:
                return null;
        }
    }
}
