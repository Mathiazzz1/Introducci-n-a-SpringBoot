package com.sanpablo.supermarket.service;

import com.sanpablo.supermarket.dto.ProductDTO;
import com.sanpablo.supermarket.entity.Product;
import com.sanpablo.supermarket.exception.BusinessException;
import com.sanpablo.supermarket.exception.ResourceNotFoundException;
import com.sanpablo.supermarket.repository.ProductRepository;
import com.sanpablo.supermarket.repository.SaleDetailRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final SaleDetailRepository saleDetailRepository;

    public ProductService(ProductRepository productRepository, SaleDetailRepository saleDetailRepository) {
        this.productRepository = productRepository;
        this.saleDetailRepository = saleDetailRepository;
    }

    public List<ProductDTO> getAll() {
        return productRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<ProductDTO> getByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category).stream().map(this::toDTO).collect(Collectors.toList());
    }

    public ProductDTO getById(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        return toDTO(product);
    }

    public ProductDTO create(ProductDTO dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setBarcode(dto.getBarcode());
        Product saved = productRepository.save(product);
        return toDTO(saved);
    }

    public ProductDTO update(Long id, ProductDTO dto) {
        Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setBarcode(dto.getBarcode());
        Product saved = productRepository.save(product);
        return toDTO(saved);
    }

    public void delete(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        if (saleDetailRepository.existsByProduct(product)) {
            throw new BusinessException("No se puede eliminar un producto con ventas asociadas");
        }
        productRepository.delete(product);
    }

    private ProductDTO toDTO(Product product) {
        return new ProductDTO(product.getProductId(), product.getName(), product.getCategory(), product.getPrice(), product.getBarcode());
    }
}
