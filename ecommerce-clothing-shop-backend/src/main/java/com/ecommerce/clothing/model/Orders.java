package com.ecommerce.clothing.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Orders {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String orderId;

	@ManyToOne
	@JoinColumn(name = "product_id")
	private Product product;

	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;

	private int quantity;

	private String orderDate; // epoch date time

	private String deliveryStatus;

	private String deliveryDate;

	private String deliveryTime; // evening, afternoon....

	private String deliveryAssigned;

	private int deliveryPersonId;

	@ManyToOne
	@JoinColumn(name = "category_size_id", nullable = false)
	private CategorySize categorySize;

	@ManyToOne
	@JoinColumn(name = "delivery_address_id")
	private DeliveryAddress deliveryAddress;

}
