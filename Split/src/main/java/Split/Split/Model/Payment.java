package Split.Split.Model;


import jakarta.persistence.*;

@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User payer;

    @ManyToOne
    private User payee;
    private Double amount;
}

