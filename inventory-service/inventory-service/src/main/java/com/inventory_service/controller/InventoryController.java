package com.inventory_service.controller;

import com.inventory_service.dto.InventoryRequest;
import com.inventory_service.entity.Inventory;
import com.inventory_service.repository.InventoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryRepository repository;

    public InventoryController(InventoryRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/reserve")
    @Transactional
    public String  reserveInventory(@RequestBody InventoryRequest request){
        Inventory inventory= repository.findByProductCode(request.getProductCode());

        if (inventory.getAvailableQuantity() <request.getQuantity()){
            throw new RuntimeException("Insufficient inventory");
        }

        inventory.setAvailableQuantity(inventory.getAvailableQuantity()-request.getQuantity());

        repository.save(inventory);
        return "INVENTORY_RESERVED";

    }

    @PostMapping("/release")
    public String releaseInventory(@RequestBody InventoryRequest request){
          Inventory inventory=repository.findByProductCode(request.getProductCode());
          inventory.setAvailableQuantity(inventory.getAvailableQuantity()+request.getQuantity());
          repository.save(inventory);
          return "INVENTORY_RELEASED";
    }

}
