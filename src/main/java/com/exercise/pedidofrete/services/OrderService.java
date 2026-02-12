package com.exercise.pedidofrete.services;

import com.exercise.pedidofrete.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    ShippingService shippingService;

    public double total(Order order){
        double orderDiscount = order.getBasic() * (order.getDiscount() * 0.01);
        double valorTotal = order.getBasic() - orderDiscount;

        return valorTotal + shippingService.shipment(order);
    }
}
