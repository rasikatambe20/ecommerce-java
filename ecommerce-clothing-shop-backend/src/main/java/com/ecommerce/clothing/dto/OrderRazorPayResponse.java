package com.ecommerce.clothing.dto;

import com.ecommerce.clothing.pg.RazorPayPaymentRequest;

import lombok.Data;

@Data
public class OrderRazorPayResponse extends CommonApiResponse {

	private RazorPayPaymentRequest razorPayRequest;

}
