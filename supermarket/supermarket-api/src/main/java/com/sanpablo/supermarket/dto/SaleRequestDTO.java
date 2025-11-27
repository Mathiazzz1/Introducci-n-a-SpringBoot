package com.sanpablo.supermarket.dto;

import java.util.List;

public class SaleRequestDTO {

    private Long branchId;
    private List<SaleItemRequestDTO> items;

    public SaleRequestDTO() {
    }

    public SaleRequestDTO(Long branchId, List<SaleItemRequestDTO> items) {
        this.branchId = branchId;
        this.items = items;
    }

    public Long getBranchId() {
        return branchId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }

    public List<SaleItemRequestDTO> getItems() {
        return items;
    }

    public void setItems(List<SaleItemRequestDTO> items) {
        this.items = items;
    }
}
