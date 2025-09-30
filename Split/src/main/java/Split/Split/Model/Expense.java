package Split.Split.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private Double amount;
    private Long createdBy;

    @ManyToOne
    private Group group;

    @OneToMany(mappedBy = "expense")
    private List<ExpenseShare> shares;
}
