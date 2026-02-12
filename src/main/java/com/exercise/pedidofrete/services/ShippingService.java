package com.exercise.pedidofrete.services;

import com.exercise.pedidofrete.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public double shipment(Order order){
        double orderValue = order.getBasic();
        if (orderValue >= 200){
            return 0;
        } else if (orderValue >= 100 && orderValue < 200) {
            return 12;
        } else {
            return 20;
        }
    }
}
