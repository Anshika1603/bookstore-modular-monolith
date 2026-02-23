package com.bookstore.inventory;

import com.bookstore.orders.OrderValidation;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final OrderValidation validator;

    public InventoryService(OrderValidation validator) {
        this.validator = validator;
    }
}
