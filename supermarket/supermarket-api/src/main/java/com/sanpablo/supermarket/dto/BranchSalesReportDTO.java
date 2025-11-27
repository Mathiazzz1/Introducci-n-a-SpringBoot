package com.sanpablo.supermarket.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class BranchSalesReportDTO {

    private Long branchId;
    private String branchName;
    private LocalDate start;
    private LocalDate end;
    private BigDecimal totalRevenue;
    private Long numberOfSales;

    public BranchSalesReportDTO() {
    }

    public BranchSalesReportDTO(Long branchId, String branchName, LocalDate start, LocalDate end, BigDecimal totalRevenue, Long numberOfSales) {
        this.branchId = branchId;
        this.branchName = branchName;
        this.start = start;
        this.end = end;
        this.totalRevenue = totalRevenue;
        this.numberOfSales = numberOfSales;
    }

    public Long getBranchId() {
        return branchId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public LocalDate getStart() {
        return start;
    }

    public void setStart(LocalDate start) {
        this.start = start;
    }

    public LocalDate getEnd() {
        return end;
    }

    public void setEnd(LocalDate end) {
        this.end = end;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public Long getNumberOfSales() {
        return numberOfSales;
    }

    public void setNumberOfSales(Long numberOfSales) {
        this.numberOfSales = numberOfSales;
    }
}
