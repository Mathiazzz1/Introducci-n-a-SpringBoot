package com.sanpablo.supermarket.repository;

import com.sanpablo.supermarket.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {

    List<Sale> findByBranch_BranchId(Long branchId);

    List<Sale> findByBranch_BranchIdAndDatetimeBetween(Long branchId, LocalDateTime start, LocalDateTime end);

    boolean existsByBranch_BranchId(Long branchId);
}
