package com.ecommerce.clothing.dto;

import com.ecommerce.clothing.model.Address;
import com.ecommerce.clothing.model.DeliveryAddress;

import lombok.Data;

@Data
public class MyOrderResponse {

	private String orderId;

	private int productId;

	private int userId;

	private String userName; // first name + last name

	private Address address;

	private String userPhone;

	private String productName;

	private String productDescription;

	private String productImage;

	private int quantity;

	private String totalPrice;

	private String orderDate;

	private String deliveryDate;

	private String deliveryStatus;

	private String deliveryPersonName;

	private String deliveryPersonContact;

	private String size;

	private DeliveryAddress deliveryAddress;

}
