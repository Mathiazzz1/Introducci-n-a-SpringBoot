package com.sanpablo.supermarket.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class SaleResponseDTO {

    private Long saleId;
    private LocalDateTime datetime;
    private Long branchId;
    private String branchName;
    private BigDecimal total;
    private List<SaleDetailResponseDTO> details;

    public SaleResponseDTO() {
    }

    public SaleResponseDTO(Long saleId, LocalDateTime datetime, Long branchId, String branchName, BigDecimal total, List<SaleDetailResponseDTO> details) {
        this.saleId = saleId;
        this.datetime = datetime;
        this.branchId = branchId;
        this.branchName = branchName;
        this.total = total;
        this.details = details;
    }

    public Long getSaleId() {
        return saleId;
    }

    public void setSaleId(Long saleId) {
        this.saleId = saleId;
    }

    public LocalDateTime getDatetime() {
        return datetime;
    }

    public void setDatetime(LocalDateTime datetime) {
        this.datetime = datetime;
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

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public List<SaleDetailResponseDTO> getDetails() {
        return details;
    }

    public void setDetails(List<SaleDetailResponseDTO> details) {
        this.details = details;
    }
}
