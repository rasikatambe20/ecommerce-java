package com.ecommerce.clothing.dto;

import java.util.ArrayList;
import java.util.List;

import com.ecommerce.clothing.model.Category;

import lombok.Data;

@Data
public class CategoryResponse extends CommonApiResponse {

	private List<Category> categories = new ArrayList<>();

}
