package Split.Split.Service;

import Split.Split.Model.ExpenseShare;
import Split.Split.Model.User;
import Split.Split.Repositry.ExpenseShareRepository;
import Split.Split.Repositry.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BalanceService {

    @Autowired
    private ExpenseShareRepository expenseShareRepository;

    @Autowired
    private UserRepository userRepository;

    public Map<String, Double> getUserBalance(Long userId) {
        List<ExpenseShare> expenseShares = expenseShareRepository.findByUserId(userId);

        double amountOwed = 0.0;

        for (ExpenseShare share : expenseShares) {
            if (share.getUser().getId().equals(userId)) {
                amountOwed += share.getAmountOwed();
            }
        }

        return Map.of("amountOwed", amountOwed);
    }

    public List<String> getAllUserBalance(){

        // 1. Fetch all users
        List<User> users = userRepository.findAll();

        // 2. Maintain a map of user balance
        Map<Long, Double> balanceMap = new HashMap<>();

        for (User user: users){
            List<ExpenseShare> shares = expenseShareRepository.findByUserId(user.getId());

            double totalOwed = 0.0;
            double totalPaid = 0.0;

            for (ExpenseShare share : shares){
                if(share.getExpense().getCreatedBy().equals(user.getId())){
                    totalPaid+= share.getAmountOwed();
                }
                else totalOwed += share.getAmountOwed();
            }
            balanceMap.put(user.getId(), totalPaid - totalOwed);
        }

        // 3. Convert balance map into transaction
        List<String> transaction = new ArrayList<>();
        Map<Long, Double> postiveBalance = new HashMap<>();
        Map<Long, Double> negativeBalance = new HashMap<>();

        // Saperate users into postive (creditors) and negative(debtors)
        for (Map.Entry<Long,Double> entry : balanceMap.entrySet()){
            if (entry.getValue() > 0){
                postiveBalance.put(entry.getKey(), entry.getValue());
            }
            else if (entry.getValue()<0){
                negativeBalance.put(entry.getKey(), entry.getValue());
            }
        }

        // 4. Match debtors to creditors
        for (Map.Entry<Long, Double> debtor : negativeBalance.entrySet()) {
            Long debtorId = debtor.getKey();
            double debtAmount = debtor.getValue();

            for (Iterator<Map.Entry<Long, Double>> iterator = postiveBalance.entrySet().iterator(); iterator.hasNext(); ) {
                Map.Entry<Long, Double> creditor = iterator.next();
                Long creditorId = creditor.getKey();
                double creditAmount = creditor.getValue();

                double settledAmount = Math.min(debtAmount, creditAmount);

                User debtorUser = userRepository.findById(debtorId).orElseThrow();
                User creditorUser = userRepository.findById(creditorId).orElseThrow();

                transaction.add(debtorUser.getName() + " owed " + settledAmount + " to " + creditorUser.getName());

                // Update balances
                debtAmount -= settledAmount;
                creditAmount -= settledAmount;

                if (creditAmount == 0) {
                    iterator.remove(); // Remove creditor if fully paid
                } else {
                    postiveBalance.put(creditorId, creditAmount);
                }

                if (debtAmount == 0) {
                    break; // Move to next debtor
                }
            }
        }

        return transaction;
    }
}
