package com.ecommerce.clothing.dto;

import lombok.Data;

@Data
public class UserLoginRequest {

	private String emailId;

	private String password;

	private String role;

	private String newPassword; // for forget password

	public static boolean validateLoginRequest(UserLoginRequest request) {
		if (request.getEmailId() == null || request.getPassword() == null || request.getRole() == null) {
			return false;
		}

		return true;
	}

	public static boolean validateForgetRequest(UserLoginRequest request) {
		if (request.getEmailId() == null || request.getNewPassword() == null) {
			return false;
		}

		return true;
	}
}
