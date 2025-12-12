package com.ecommerce.clothing.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.clothing.dao.DeliveryAddressDao;
import com.ecommerce.clothing.model.DeliveryAddress;

@Service
public class DeliveryAddressServiceImpl implements DeliveryAddressService {

	@Autowired
	private DeliveryAddressDao deliveryAddressDao;

	@Override
	public DeliveryAddress add(DeliveryAddress address) {
		// TODO Auto-generated method stub
		return deliveryAddressDao.save(address);
	}

	@Override
	public DeliveryAddress getById(int addressId) {
		// TODO Auto-generated method stub
		return deliveryAddressDao.findById(addressId).orElse(null);
	}

}
