
package com.hostel.repository;

import com.hostel.model.HostelStudent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface HostelRepository extends JpaRepository<HostelStudent, Long> {

    // Search students by name
    List<HostelStudent> findByStudentNameContainingIgnoreCase(String name);

    // Check whether a student name already exists
    boolean existsByStudentNameIgnoreCase(String studentName);

    // Check duplicate name during update, excluding the current student
    boolean existsByStudentNameIgnoreCaseAndIdNot(
        String studentName, Long id
    );

    // Search students by room number
    List<HostelStudent> findByRoomNumberIgnoreCase(String roomNumber);

    // Calculate total hostel fees
    @Query("select coalesce(sum(s.totalFees), 0) from HostelStudent s")
    BigDecimal sumTotalFees();

    // Calculate collected fees
    @Query("select coalesce(sum(s.feesPaid), 0) from HostelStudent s")
    BigDecimal sumFeesPaid();

    // Calculate pending fees
    @Query("select coalesce(sum(s.pendingFees), 0) from HostelStudent s")
    BigDecimal sumPendingFees();
}
