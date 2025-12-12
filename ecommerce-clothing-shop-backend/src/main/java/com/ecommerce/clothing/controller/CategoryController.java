package com.ecommerce.clothing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.clothing.dto.CategoryResponse;
import com.ecommerce.clothing.dto.CommonApiResponse;
import com.ecommerce.clothing.model.Category;
import com.ecommerce.clothing.model.CategorySize;
import com.ecommerce.clothing.resource.CategoryResource;

@RestController
@RequestMapping("api/category")
@CrossOrigin(origins = "http://localhost:3000")
public class CategoryController {

	@Autowired
	private CategoryResource categoryResource;

	@GetMapping("all")
	public ResponseEntity<CategoryResponse> getAllCategories() {
		return categoryResource.getAllCategories();
	}

	@PostMapping("add")
	public ResponseEntity<CommonApiResponse> add(@RequestBody Category category) {
		return categoryResource.add(category);
	}

	@PostMapping("/size/add")
	public ResponseEntity<CommonApiResponse> addCategorySize(@RequestBody CategorySize categorySize) {
		return categoryResource.addCategorySize(categorySize);
	}
	
	@GetMapping("/size/fetch")
    public ResponseEntity<?> getSizesByCategory(@RequestParam int categoryId) {
        return categoryResource.getSizesByCategory(categoryId);
    }

}
