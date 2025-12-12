package com.ecommerce.clothing.dto;

import java.util.ArrayList;
import java.util.List;

import com.ecommerce.clothing.model.User;

import lombok.Data;

@Data
public class UserResponse extends CommonApiResponse {

	private List<User> users = new ArrayList<>();

	private String jwtToken;

}
