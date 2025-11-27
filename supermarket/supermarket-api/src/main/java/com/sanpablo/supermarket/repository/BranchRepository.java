package com.sanpablo.supermarket.repository;

import com.sanpablo.supermarket.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BranchRepository extends JpaRepository<Branch, Long> {
}
