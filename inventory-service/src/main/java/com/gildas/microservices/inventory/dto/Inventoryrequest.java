package com.gildas.microservices.inventory.dto;

import com.gildas.microservices.inventory.model.Inventory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Inventoryrequest {
    private  String skuCode;
    private  Integer quantity;

    public Inventory toInventory(Inventoryrequest inventoryrequest)
    {
        Inventory inventory= new Inventory();
        inventory.setQuantity(inventoryrequest.quantity);
        inventory.setSkuCode(inventoryrequest.skuCode);
        return  inventory;
    }


}
