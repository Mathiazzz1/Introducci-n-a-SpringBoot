package com.sanpablo.supermarket.controller;

import com.sanpablo.supermarket.dto.SaleRequestDTO;
import com.sanpablo.supermarket.dto.SaleResponseDTO;
import com.sanpablo.supermarket.service.SaleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/sales")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }

    @PostMapping
    public ResponseEntity<SaleResponseDTO> create(@RequestBody SaleRequestDTO request) {
        SaleResponseDTO created = saleService.createSale(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<SaleResponseDTO> getAll() {
        return saleService.getAll();
    }

    @GetMapping("/{saleId}")
    public SaleResponseDTO getById(@PathVariable Long saleId) {
        return saleService.getById(saleId);
    }

    @GetMapping("/branch/{branchId}")
    public List<SaleResponseDTO> getByBranch(@PathVariable Long branchId) {
        return saleService.getByBranch(branchId);
    }
}
