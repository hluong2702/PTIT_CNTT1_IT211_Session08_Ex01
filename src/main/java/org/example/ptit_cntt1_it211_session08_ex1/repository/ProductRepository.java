package org.example.ptit_cntt1_it211_session08_ex1.repository;

import org.example.ptit_cntt1_it211_session08_ex1.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsBySku(String sku);

    @Modifying
    @Transactional
    @Query("update Product p set p.quantity = p.quantity + :quantity where p.sku = :sku")
    int stockInBySku(@Param("sku") String sku, @Param("quantity") int quantity);

    @Modifying
    @Transactional
    @Query("""
            update Product p
            set p.quantity = p.quantity - :quantity
            where p.sku = :sku and p.quantity >= :quantity
            """)
    int stockOutBySku(@Param("sku") String sku, @Param("quantity") int quantity);

    @Query("select coalesce(sum(p.quantity), 0) from Product p")
    Long totalQuantity();

    @Query("select coalesce(sum(p.quantity * p.price), 0.0) from Product p")
    Double totalValue();
}
