package com.sanpablo.supermarket.service;

import com.sanpablo.supermarket.dto.BranchSalesReportDTO;
import com.sanpablo.supermarket.dto.TopProductDTO;
import com.sanpablo.supermarket.entity.Branch;
import com.sanpablo.supermarket.entity.Sale;
import com.sanpablo.supermarket.exception.ResourceNotFoundException;
import com.sanpablo.supermarket.repository.BranchRepository;
import com.sanpablo.supermarket.repository.SaleDetailRepository;
import com.sanpablo.supermarket.repository.SaleRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class ReportService {

    private final BranchRepository branchRepository;
    private final SaleRepository saleRepository;
    private final SaleDetailRepository saleDetailRepository;

    public ReportService(BranchRepository branchRepository, SaleRepository saleRepository, SaleDetailRepository saleDetailRepository) {
        this.branchRepository = branchRepository;
        this.saleRepository = saleRepository;
        this.saleDetailRepository = saleDetailRepository;
    }

    public BranchSalesReportDTO getBranchSales(Long branchId, LocalDate start, LocalDate end) {
        Branch branch = branchRepository.findById(branchId).orElseThrow(() -> new ResourceNotFoundException("Branch not found: " + branchId));
        LocalDateTime startDateTime = start.atStartOfDay();
        LocalDateTime endDateTime = end.atTime(LocalTime.MAX);
        List<Sale> sales = saleRepository.findByBranch_BranchIdAndDatetimeBetween(branchId, startDateTime, endDateTime);
        BigDecimal totalRevenue = sales.stream().map(Sale::getTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
        Long count = (long) sales.size();
        return new BranchSalesReportDTO(branch.getBranchId(), branch.getName(), start, end, totalRevenue, count);
    }

    public List<TopProductDTO> getTopProducts(int limit) {
        return saleDetailRepository.findTopProducts(PageRequest.of(0, limit));
    }
}
