package org.example.ptit_cntt1_it211_session08_ex1.service;

import org.example.ptit_cntt1_it211_session08_ex1.dto.InventoryInspectionResponse;
import org.example.ptit_cntt1_it211_session08_ex1.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryService {

    private final ProductRepository productRepository;

    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public void stockIn(String sku, int quantity, String username, String role) {
        int updatedRows = productRepository.stockInBySku(sku, quantity);
        if (updatedRows == 0) {
            throw new RuntimeException("Product with SKU " + sku + " not found");
        }
    }

    @Transactional
    public void stockOut(String sku, int quantity, String username, String role) {
        int updatedRows = productRepository.stockOutBySku(sku, quantity);
        if (updatedRows > 0) {
            return;
        }

        if (!productRepository.existsBySku(sku)) {
            throw new RuntimeException("Product with SKU " + sku + " not found");
        }
        throw new RuntimeException("Stock out failed: insufficient quantity for SKU " + sku);
    }

    @Transactional(readOnly = true)
    public InventoryInspectionResponse inspectInventory(String username, String role) {
        Long totalQuantity = productRepository.totalQuantity();
        Double totalValue = productRepository.totalValue();
        return new InventoryInspectionResponse(totalQuantity, totalValue);
    }

    @Transactional
    public void deleteProduct(Long id, String username, String role) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product with id " + id + " not found");
        }
        productRepository.deleteById(id);
    }
}
