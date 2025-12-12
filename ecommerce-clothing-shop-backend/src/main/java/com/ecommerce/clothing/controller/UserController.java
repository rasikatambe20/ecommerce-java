package com.ecommerce.clothing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.clothing.dto.AddUserRequest;
import com.ecommerce.clothing.dto.UserLoginRequest;
import com.ecommerce.clothing.dto.UserResponse;
import com.ecommerce.clothing.dto.UserVerifyRegisterRequest;
import com.ecommerce.clothing.model.DeliveryAddress;
import com.ecommerce.clothing.resource.UserResource;
import com.fasterxml.jackson.core.JsonProcessingException;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("api/user")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

	@Autowired
	UserResource userResource;
//
//	@PostMapping("register")
//	public ResponseEntity<UserResponse> registerUser(@RequestBody AddUserRequest userRequest) {
//		return this.userResource.registerUser(userRequest);
//	}

	@PostMapping("register")
	public ResponseEntity<UserResponse> registerUser(@RequestBody AddUserRequest userRequest) {
		return this.userResource.registerUser(userRequest);
	}

	@PostMapping("verify/register")
	public ResponseEntity<?> verifyAndRegister(@RequestBody UserVerifyRegisterRequest request) {
		return this.userResource.verifyAndRegister(request);
	}

	@PostMapping("login")
	public ResponseEntity<UserResponse> loginUser(@RequestBody UserLoginRequest loginRequest) {
		return this.userResource.loginUser(loginRequest);
	}

	@GetMapping("deliveryperson/all")
	public ResponseEntity<UserResponse> getAllDeliveryPersons() {
		return this.userResource.getAllDeliveryPersons();
	}

	@GetMapping("supplier/all")
	public ResponseEntity<UserResponse> getAllSuppliers() {
		return this.userResource.getAllSuppliers();
	}

	@GetMapping("/fetch/role-wise")
	public ResponseEntity<UserResponse> fetchAllUsersByRole(@RequestParam("role") String role)
			throws JsonProcessingException {
		return userResource.getUsersByRole(role);
	}

	@PostMapping("forget-password")
	public ResponseEntity<UserResponse> forgetPassword(@RequestBody UserLoginRequest request) {
		return this.userResource.forgetPassword(request);
	}

	@PostMapping("verify/forget")
	public ResponseEntity<?> verifyAndChangePassword(@RequestBody UserVerifyRegisterRequest request) {
		return this.userResource.verifyAndChangePassword(request);
	}

	@PostMapping("/add/delivery/address")
	@Operation(summary = "Api to add the delivery address")
	public ResponseEntity<UserResponse> addCustomerDeliveryAddress(@RequestBody DeliveryAddress address) {
		return userResource.addCustomerDeliveryAddress(address);
	}

	@DeleteMapping("/delivery/address/delete")
	@Operation(summary = "Api to delete the delivery address")
	public ResponseEntity<UserResponse> deleteDeliveryAddress(@RequestParam("addressId") int addressId) {
		return userResource.getDeliveryAddress(addressId);
	}

}
