package com.ecommerce.clothing.dto;

import com.ecommerce.clothing.model.User;

import lombok.Data;

@Data
public class UserVerifyRegisterRequest {

	private User user;

	private String otp;

}
