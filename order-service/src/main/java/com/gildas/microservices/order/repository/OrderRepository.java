package com.gildas.microservices.order.repository;

import com.gildas.microservices.order.model.Order;
import lombok.Getter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {

}
