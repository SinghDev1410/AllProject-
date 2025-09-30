package com.SplitWise.Splitwise.Model.expense;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExpenseData {
    private String name;

    public ExpenseData(String name) {
        this.name = name;
    }
}
