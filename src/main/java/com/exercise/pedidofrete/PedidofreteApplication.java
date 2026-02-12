package com.exercise.pedidofrete;

import com.exercise.pedidofrete.entities.Order;
import com.exercise.pedidofrete.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PedidofreteApplication implements CommandLineRunner {

	@Autowired
	OrderService orderService;

	public static void main(String[] args) {
		SpringApplication.run(PedidofreteApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Order order = new Order(1034,150.00,20);

		System.out.println("Pedido código " + order.getCode());
		System.out.println("Valor Total: " + orderService.total(order));

		Order order2 = new Order(2282,800.00,10.0);

		System.out.println("Pedido código " + order2.getCode());
		System.out.println("Valor Total: " + orderService.total(order2));

		Order order3= new Order(1309,95.90,0.0);

		System.out.println("Pedido código " + order3.getCode());
		System.out.println("Valor Total: " + orderService.total(order3));
	}
}
