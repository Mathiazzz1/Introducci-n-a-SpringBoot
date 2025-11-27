package com.sanpablo.supermarket.dto;

import java.math.BigDecimal;

public class ProductDTO {

    private Long id;
    private String name;
    private String category;
    private BigDecimal price;
    private String barcode;

    public ProductDTO() {
    }

    public ProductDTO(Long id, String name, String category, BigDecimal price, String barcode) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.barcode = barcode;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }
}
