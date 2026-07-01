package com.gildas.microservices.order.service;

import com.gildas.microservices.order.client.InventoryClient;
import com.gildas.microservices.order.dto.OrderRequest;
import com.gildas.microservices.order.model.Order;
import com.gildas.microservices.order.repository.OrderRepository;
import lombok.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Getter
@Setter
@Service
public class OrderService {

    private OrderRepository orderRepository;
    private InventoryClient inventoryClient;

    public List<Order> getAllOrder() {
        return orderRepository.findAll();
    }

    public Order addOrder(OrderRequest orderRequest) {
       boolean check= inventoryClient.isInStock(orderRequest.getSkuCode(),orderRequest.getQuantity());
       if(check)
       {
           Order order=new Order();
           order.setQuantity(orderRequest.getQuantity());
           order.setOrderNumber(UUID.randomUUID().toString());
           order.setPrice(orderRequest.getPrice());
           order.setSkuCode(orderRequest.getSkuCode());
           return orderRepository.save(order);
       } else throw  new RuntimeException(" the Product wiht skuCode "+orderRequest.getSkuCode()+" is not exist or quantity is greater than stock");

    }


}
