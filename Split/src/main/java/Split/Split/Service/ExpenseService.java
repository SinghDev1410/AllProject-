package Split.Split.Service;

import Split.Split.Model.Expense;
import Split.Split.Model.ExpenseShare;
import Split.Split.Model.SplitType;
import Split.Split.Model.User;
import Split.Split.Repositry.ExpenseRepository;
import Split.Split.Repositry.ExpenseShareRepository;
import Split.Split.Repositry.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private ExpenseShareRepository expenseShareRepository;


    @Autowired
    private UserRepository userRepository; // ✅ Inject User Repository

    public Expense addExpense(Long payerId,
                              Double totalAmount,
                              List<Long> participantIds,
                              SplitType splitType,
                              List<Double> splitValues) {

        Expense expense = new Expense();
        expense.setCreatedBy(payerId);
        expense.setAmount(totalAmount);
        expense.setDescription("Expense of " + totalAmount);

        expense = expenseRepository.save(expense);  // ✅ Save Expense first

        List<ExpenseShare> expenseShares = new ArrayList<>();
        double amountPerPerson = 0.0;

        switch (splitType) {
            case EQUAL:
                amountPerPerson = totalAmount / participantIds.size();
                for (Long participantId : participantIds) {  // ✅ Fix: Use for loop instead of forEach
                    User participant = userRepository.findById(participantId)
                            .orElseThrow(() -> new RuntimeException("User not found: " + participantId));
                    expenseShares.add(new ExpenseShare(expense, participant, amountPerPerson));
                }
                break;

            case PERCENTAGE:
                for (int i = 0; i < participantIds.size(); i++) {
                    int finalI = i;
                    User participant = userRepository.findById(participantIds.get(i))
                            .orElseThrow(() -> new RuntimeException("User not found: " + participantIds.get(finalI)));
                    double shareAmount = (splitValues.get(i) / 100) * totalAmount;
                    expenseShares.add(new ExpenseShare(expense, participant, shareAmount));
                }
                break;

            case EXACT:
                for (int i = 0; i < participantIds.size(); i++) {
                    int finalI = i;
                    User participant = userRepository.findById(participantIds.get(i))
                            .orElseThrow(() -> new RuntimeException("User not found: " + participantIds.get(finalI)));
                    expenseShares.add(new ExpenseShare(expense, participant, splitValues.get(i)));
                }
                break;
        }

        expenseShareRepository.saveAll(expenseShares);  // ✅ Save shares after linking correct User
        expense.setShares(expenseShares);

        return expense;
    }

    public List<Expense> getExpenseByUser(Long userId){

        // Fetch expenses created by the user
        List<Expense> createdExpense = expenseRepository.findByCreatedBy(userId);

        // Fetch expense where the user is a participant
        List<Expense> participantedExpenses = expenseRepository.findByParticipantId(userId);

        // Merge both lists and remove duplicates
        Set<Expense> allExpense = new HashSet<>();
        allExpense.addAll(createdExpense);
        allExpense.addAll(participantedExpenses);

        return new ArrayList<>(allExpense);
    }

}
