package org.example.ptit_cntt1_it211_session08_ex1.aspect;

import java.time.LocalDateTime;
import org.example.ptit_cntt1_it211_session08_ex1.entity.InventoryLog;
import org.example.ptit_cntt1_it211_session08_ex1.repository.InventoryLogRepository;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ActivityLoggingAspect {

    private final InventoryLogRepository inventoryLogRepository;

    public ActivityLoggingAspect(InventoryLogRepository inventoryLogRepository) {
        this.inventoryLogRepository = inventoryLogRepository;
    }

    @AfterReturning("execution(* org.example.ptit_cntt1_it211_session08_ex1.service.InventoryService.stockIn(..)) && args(sku, quantity, username, role)")
    public void logStockIn(String sku, int quantity, String username, String role) {
        saveLog(username, "STOCK_IN", quantity, sku);
    }

    @AfterReturning("execution(* org.example.ptit_cntt1_it211_session08_ex1.service.InventoryService.stockOut(..)) && args(sku, quantity, username, role)")
    public void logStockOut(String sku, int quantity, String username, String role) {
        saveLog(username, "STOCK_OUT", quantity, sku);
    }

    private void saveLog(String username, String action, int quantity, String sku) {
        LocalDateTime now = LocalDateTime.now();
        String detail = "[" + now + "] - User: " + username
                + " performed " + action + " successfully. Quantity changed: " + quantity
                + ". SKU: " + sku;

        InventoryLog log = new InventoryLog();
        log.setTimestamp(now);
        log.setUsername(username);
        log.setAction(action);
        log.setDetail(detail);
        inventoryLogRepository.save(log);
    }
}
