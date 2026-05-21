package org.example.ptit_cntt1_it211_session08_ex1.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("execution(* org.example.ptit_cntt1_it211_session08_ex1.service.InventoryService.deleteProduct(..)) && args(id, username, role)")
    public void checkDeletePermission(Long id, String username, String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException("User " + username + " does not have permission to delete product");
        }
    }
}
