package Split.Split.Controller;

import Split.Split.Service.DebtSimplificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/settlements")
public class DebtSimplificationController {

    @Autowired
    private DebtSimplificationService debtSimplificationService;

    @PostMapping("/simplify")
    public ResponseEntity<List<String>> simplifyDebts(@RequestBody Map<Long, Double> balances) {
        return ResponseEntity.ok(debtSimplificationService.simplifyDebts(balances));
    }
}