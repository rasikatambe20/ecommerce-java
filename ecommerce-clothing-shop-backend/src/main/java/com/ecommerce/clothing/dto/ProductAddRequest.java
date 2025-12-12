package com.ecommerce.clothing.dto;

import java.math.BigDecimal;

import org.springframework.beans.BeanUtils;
import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.clothing.model.Product;

import lombok.Data;

@Data
public class ProductAddRequest {

	private int id;
	private String title;
	private String description;
	private int quantity; // to add or minus product from suppliedQuantity and quantity
	private BigDecimal price;
	private int categoryId;
	private BigDecimal purchasePrice;
	private int supplierId;
	private MultipartFile image;
	private MultipartFile image2;
	private MultipartFile image3;
	private MultipartFile image4;

	public static Product toEntity(ProductAddRequest dto) {
		Product entity = new Product();
		BeanUtils.copyProperties(dto, entity, "image", "categoryId");
		return entity;
	}

	public static boolean validateProduct(ProductAddRequest request) {
		if (request.getTitle() == null || request.getDescription() == null || request.getPrice() == null
				|| request.getImage() == null || request.getImage2() == null || request.getImage3() == null
				|| request.getImage4() == null || request.getQuantity() < 0 || request.getCategoryId() == 0
				|| request.getSupplierId() == 0 || request.getPurchasePrice() == null) {
			return false;
		}

		// Additional validation logic if needed

		return true;
	}

	public static boolean validateUpdateProduct(ProductAddRequest request) {
		if (request.getId() == 0 || request.getTitle() == null || request.getDescription() == null
				|| request.getPrice() == null || request.getImage() == null || request.getCategoryId() == 0
				|| request.getSupplierId() == 0 || request.getPurchasePrice() == null) {
			return false;
		}

		// Additional validation logic if needed

		return true;
	}
}
