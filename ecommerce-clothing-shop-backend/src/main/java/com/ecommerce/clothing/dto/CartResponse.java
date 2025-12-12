package com.ecommerce.clothing.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class CartResponse extends CommonApiResponse {

	private String totalCartPrice;

	private List<CartDataResponse> cartData = new ArrayList();

}
