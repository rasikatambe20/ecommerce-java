package com.ecommerce.clothing.dto;

import java.util.List;

import lombok.Data;

@Data
public class OrderDataResponse extends CommonApiResponse {

	private List<MyOrderResponse> orderResponse;

	private String totalCartPrice;

}
