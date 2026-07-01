package com.gildas.microservices.inventory.service;

import com.gildas.microservices.inventory.dto.Inventoryrequest;
import com.gildas.microservices.inventory.model.Inventory;
import com.gildas.microservices.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {
    private InventoryRepository inventoryRepository;

    public  boolean isInStock( String skuCode, Integer quantity){
        return inventoryRepository.existsBySkuCodeAndQuantityIsGreaterThanEqual(skuCode,quantity);
    }

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

//    public  boolean isInStock(String skuCode, int quantity){
//        if(((inventoryRepository.findBySkuCode(skuCode)).getQuantity())<quantity)
//            return false;
//        return true;
//    }
//
    public Inventory addInventory(Inventoryrequest inventoryrequest) {
        Inventory inventory = inventoryrequest.toInventory(inventoryrequest);
//        Inventory inventory= new Inventory();
//        inventory.setSkuCode(inventoryrequest.getSkuCode());
//        inventory.setQuantity(inventoryrequest.getQuantity());

        return inventoryRepository.save(inventory);
    }

    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }
}
