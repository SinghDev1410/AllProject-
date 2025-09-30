package Split.Split.Repositry;


import Split.Split.Model.Expense;
import Split.Split.Model.ExpenseShare;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // Get expense created by a user
    List<Expense> findByCreatedBy(Long userId);

    // Get expense where user is a participant
    @Query("SELECT e FROM Expense e JOIN e.shares s WHERE s.user.id = :userId")
    List<Expense> findByParticipantId(@Param("userId") Long userId);
}



