package org.example.ptit_cntt1_it211_session08_ex1.controller;

import jakarta.validation.Valid;
import org.example.ptit_cntt1_it211_session08_ex1.dto.InventoryInspectionResponse;
import org.example.ptit_cntt1_it211_session08_ex1.dto.StockRequest;
import org.example.ptit_cntt1_it211_session08_ex1.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {
        inventoryService.stockIn(request.sku(), request.quantity(), username, role);
        return ResponseEntity.ok("Stock in successful");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {
        inventoryService.stockOut(request.sku(), request.quantity(), username, role);
        return ResponseEntity.ok("Stock out successful");
    }

    @GetMapping("/inspect")
    public ResponseEntity<InventoryInspectionResponse> inspect(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {
        return ResponseEntity.ok(inventoryService.inspectInventory(username, role));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long id,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {
        inventoryService.deleteProduct(id, username, role);
        return ResponseEntity.ok("Deleted product with id " + id);
    }
}
