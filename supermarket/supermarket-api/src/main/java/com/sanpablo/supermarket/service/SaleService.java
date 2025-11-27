package com.sanpablo.supermarket.service;

import com.sanpablo.supermarket.dto.SaleDetailResponseDTO;
import com.sanpablo.supermarket.dto.SaleItemRequestDTO;
import com.sanpablo.supermarket.dto.SaleRequestDTO;
import com.sanpablo.supermarket.dto.SaleResponseDTO;
import com.sanpablo.supermarket.entity.Branch;
import com.sanpablo.supermarket.entity.Product;
import com.sanpablo.supermarket.entity.Sale;
import com.sanpablo.supermarket.entity.SaleDetail;
import com.sanpablo.supermarket.exception.ResourceNotFoundException;
import com.sanpablo.supermarket.repository.BranchRepository;
import com.sanpablo.supermarket.repository.ProductRepository;
import com.sanpablo.supermarket.repository.SaleRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SaleService {

    private final SaleRepository saleRepository;
    private final BranchRepository branchRepository;
    private final ProductRepository productRepository;

    public SaleService(SaleRepository saleRepository, BranchRepository branchRepository, ProductRepository productRepository) {
        this.saleRepository = saleRepository;
        this.branchRepository = branchRepository;
        this.productRepository = productRepository;
    }

    public SaleResponseDTO createSale(SaleRequestDTO request) {
        Branch branch = branchRepository.findById(request.getBranchId()).orElseThrow(() -> new ResourceNotFoundException("Branch not found: " + request.getBranchId()));
        Sale sale = new Sale();
        sale.setBranch(branch);
        sale.setDatetime(LocalDateTime.now());
        BigDecimal total = BigDecimal.ZERO;
        for (SaleItemRequestDTO item : request.getItems()) {
            Product product = productRepository.findById(item.getProductId()).orElseThrow(() -> new ResourceNotFoundException("Product not found: " + item.getProductId()));
            BigDecimal unitPrice = product.getPrice();
            BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(item.getQuantity()));
            SaleDetail detail = new SaleDetail();
            detail.setProduct(product);
            detail.setQuantity(item.getQuantity());
            detail.setUnitPrice(unitPrice);
            detail.setSubtotal(subtotal);
            sale.addDetail(detail);
            total = total.add(subtotal);
        }
        sale.setTotal(total);
        Sale saved = saleRepository.save(sale);
        return toDTO(saved);
    }

    public List<SaleResponseDTO> getAll() {
        return saleRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public SaleResponseDTO getById(Long id) {
        Sale sale = saleRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Sale not found: " + id));
        return toDTO(sale);
    }

    public List<SaleResponseDTO> getByBranch(Long branchId) {
        return saleRepository.findByBranch_BranchId(branchId).stream().map(this::toDTO).collect(Collectors.toList());
    }

    private SaleResponseDTO toDTO(Sale sale) {
        List<SaleDetailResponseDTO> details = sale.getDetails().stream().map(d -> new SaleDetailResponseDTO(d.getProduct().getProductId(), d.getProduct().getName(), d.getQuantity(), d.getUnitPrice(), d.getSubtotal())).collect(Collectors.toList());
        return new SaleResponseDTO(sale.getSaleId(), sale.getDatetime(), sale.getBranch().getBranchId(), sale.getBranch().getName(), sale.getTotal(), details);
    }
}
