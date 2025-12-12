package com.ecommerce.clothing.service;

import com.ecommerce.clothing.model.DeliveryAddress;

public interface DeliveryAddressService {

	DeliveryAddress add(DeliveryAddress address);
	
	DeliveryAddress getById(int addressId);
	
}
