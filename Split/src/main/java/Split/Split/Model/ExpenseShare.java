package Split.Split.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class ExpenseShare {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "expense_id", nullable = false)
    @JsonIgnore  // ✅ Prevents infinite recursion
    private Expense expense;

    private Double amountOwed;

    public ExpenseShare(Expense expense, User user, Double amountOwed) { // ✅ Accept User object
        this.expense = expense;
        this.user = user;
        this.amountOwed = amountOwed;
    }

    // Getters and Setters
}

