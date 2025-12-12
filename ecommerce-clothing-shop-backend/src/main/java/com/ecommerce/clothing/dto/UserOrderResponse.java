package com.ecommerce.clothing.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class UserOrderResponse extends CommonApiResponse {

	List<MyOrderResponse> orders = new ArrayList<>();

}
