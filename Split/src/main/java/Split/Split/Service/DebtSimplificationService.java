package Split.Split.Service;

import Split.Split.Model.Pair;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DebtSimplificationService {

    public List<String> simplifyDebts(Map<Long, Double> balances) {
        PriorityQueue<Pair<Long, Double>> debtQueue = new PriorityQueue<>(Comparator.comparingDouble(Pair::getValue));
        PriorityQueue<Pair<Long, Double>> creditQueue = new PriorityQueue<>((a, b) -> Double.compare(b.getValue(), a.getValue()));

        for (Map.Entry<Long, Double> entry : balances.entrySet()) {
            if (entry.getValue() < 0) {
                debtQueue.add(new Pair<>(entry.getKey(), entry.getValue()));
            } else if (entry.getValue() > 0) {
                creditQueue.add(new Pair<>(entry.getKey(), entry.getValue()));
            }
        }

        List<String> transactions = new ArrayList<>();
        while (!debtQueue.isEmpty() && !creditQueue.isEmpty()) {
            Pair<Long, Double> debtor = debtQueue.poll();
            Pair<Long, Double> creditor = creditQueue.poll();

            double amount = Math.min(-debtor.getValue(), creditor.getValue());
            transactions.add("User " + debtor.getKey() + " pays " + amount + " to User " + creditor.getKey());

            if (-debtor.getValue() > amount) {
                debtQueue.add(new Pair<>(debtor.getKey(), debtor.getValue() + amount));
            }
            if (creditor.getValue() > amount) {
                creditQueue.add(new Pair<>(creditor.getKey(), creditor.getValue() - amount));
            }
        }
        return transactions;
    }
}
