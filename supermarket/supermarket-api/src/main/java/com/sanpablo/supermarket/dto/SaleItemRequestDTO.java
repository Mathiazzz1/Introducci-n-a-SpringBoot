package com.sanpablo.supermarket.dto;

public class SaleItemRequestDTO {

    private Long productId;
    private Integer quantity;

    public SaleItemRequestDTO() {
    }

    public SaleItemRequestDTO(Long productId, Integer quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
