package com.sanpablo.supermarket.repository;

import com.sanpablo.supermarket.dto.TopProductDTO;
import com.sanpablo.supermarket.entity.Product;
import com.sanpablo.supermarket.entity.SaleDetail;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface SaleDetailRepository extends JpaRepository<SaleDetail, Long> {

    boolean existsByProduct(Product product);

    @Query("SELECT new com.sanpablo.supermarket.dto.TopProductDTO(sd.product.productId, sd.product.name, SUM(sd.quantity)) FROM SaleDetail sd GROUP BY sd.product.productId, sd.product.name ORDER BY SUM(sd.quantity) DESC")
    List<TopProductDTO> findTopProducts(Pageable pageable);
}
