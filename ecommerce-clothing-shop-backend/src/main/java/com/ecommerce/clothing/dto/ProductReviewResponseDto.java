package com.ecommerce.clothing.dto;

import java.util.ArrayList;
import java.util.List;

import com.ecommerce.clothing.model.Review;

import lombok.Data;

@Data
public class ProductReviewResponseDto extends CommonApiResponse {

	private List<Review> reviews = new ArrayList<>();

	private double averageRating = 0.0;

}
