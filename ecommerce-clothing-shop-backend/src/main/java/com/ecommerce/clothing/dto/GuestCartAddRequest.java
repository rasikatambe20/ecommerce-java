package com.ecommerce.clothing.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class GuestCartAddRequest {

	private int userId;

	private List<GuestCart> carts = new ArrayList<>();

}
