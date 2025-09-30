package Split.Split.Controller;

import Split.Split.Model.Expense;
import Split.Split.Model.ExpenseRequest;
import Split.Split.Service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/expense")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<Expense> addExpense(@RequestBody ExpenseRequest expenseRequest){
      Expense expense = expenseService.addExpense(
              expenseRequest.getPayerId(),
              expenseRequest.getTotalAmount(),
              expenseRequest.getParticipantIds(),
              expenseRequest.getSplitType(),
              expenseRequest.getSplitValues()
      );
    return ResponseEntity.status(HttpStatus.CREATED).body(expense);

    }

    // To get all expense for a user
    @GetMapping("/user/{userId}")
    public  ResponseEntity<List<Expense>> getUserExpense (@PathVariable Long userId){
        List<Expense> expenses = expenseService.getExpenseByUser(userId);
        return ResponseEntity.ok(expenses);
    }


}
