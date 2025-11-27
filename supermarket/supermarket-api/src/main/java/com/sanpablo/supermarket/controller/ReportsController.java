package com.sanpablo.supermarket.controller;

import com.sanpablo.supermarket.dto.BranchSalesReportDTO;
import com.sanpablo.supermarket.dto.TopProductDTO;
import com.sanpablo.supermarket.service.ReportService;
import org.springframework.web.bind.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reports")
public class ReportsController {

    private final ReportService reportService;

    public ReportsController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/branch-sales")
    public BranchSalesReportDTO getBranchSales(@RequestParam("branch_id") Long branchId, @RequestParam("start") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start, @RequestParam("end") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return reportService.getBranchSales(branchId, start, end);
    }

    @GetMapping("/top-products")
    public List<TopProductDTO> getTopProducts(@RequestParam(name = "limit", defaultValue = "5") int limit) {
        return reportService.getTopProducts(limit);
    }
}
