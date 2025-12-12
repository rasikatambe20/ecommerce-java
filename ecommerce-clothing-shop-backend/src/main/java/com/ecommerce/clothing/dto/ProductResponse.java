package com.ecommerce.clothing.dto;

import java.util.ArrayList;
import java.util.List;

import com.ecommerce.clothing.model.Product;

import lombok.Data;

@Data
public class ProductResponse extends CommonApiResponse {

	private List<Product> products = new ArrayList<>();

}
