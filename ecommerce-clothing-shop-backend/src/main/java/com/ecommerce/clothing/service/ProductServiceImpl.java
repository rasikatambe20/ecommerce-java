package com.ecommerce.clothing.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.clothing.dao.ProductDao;
import com.ecommerce.clothing.model.Product;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductDao productDao;

	@Override
	public void addProduct(Product product) {

		this.productDao.save(product);
	}

}
