package Split.Split.Controller;

import Split.Split.Service.BalanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/balances")
public class BalanceController {

    @Autowired
    private BalanceService balanceService;

    @GetMapping("/{userId}")
    public ResponseEntity<Map<String, Double>> getUserBalance(@PathVariable Long userId) {
        return ResponseEntity.ok(balanceService.getUserBalance(userId)); // ✅ Correct method call
    }

    // Get final balances of all users
    @GetMapping("/final")
    public ResponseEntity<List<String>> getAllUserBalances() {
        return ResponseEntity.ok(balanceService.getAllUserBalance());
    }
}


