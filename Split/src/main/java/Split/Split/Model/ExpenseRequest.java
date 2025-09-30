package Split.Split.Model;

import lombok.Data;

import java.util.List;

@Data
public class ExpenseRequest {
    private Long payerId;
    private Double totalAmount;
    private List<Long> participantIds;
    private SplitType splitType;
    private List<Double> splitValues;
}
