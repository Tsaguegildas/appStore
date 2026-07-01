package com.gildas.microservices.inventory.controller;

import com.gildas.microservices.inventory.dto.Inventoryrequest;
import com.gildas.microservices.inventory.model.Inventory;
import com.gildas.microservices.inventory.service.InventoryService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    private InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public  ResponseEntity<List<Inventory>> getAllInventory(){
        return ResponseEntity.ok(inventoryService.getAllInventory());
    }

    @GetMapping("/isInStock")
    public  Boolean isInStock(@RequestParam String skuCode,@RequestParam int quantity){
        return inventoryService.isInStock(skuCode,quantity);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Inventory> addInventory (@RequestBody Inventoryrequest inventoryRequest){
        return ResponseEntity.ok(inventoryService.addInventory(inventoryRequest));
    }

}

