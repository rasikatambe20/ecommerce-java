package com.ecommerce.clothing.resource;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import com.ecommerce.clothing.dao.CategoryDao;
import com.ecommerce.clothing.dao.CategorySizeDao;
import com.ecommerce.clothing.dto.CategoryResponse;
import com.ecommerce.clothing.dto.CommonApiResponse;
import com.ecommerce.clothing.exception.CategorySaveFailedException;
import com.ecommerce.clothing.model.Category;
import com.ecommerce.clothing.model.CategorySize;

@Component
public class CategoryResource {

	@Autowired
	private CategoryDao categoryDao;

	@Autowired
	private CategorySizeDao categorySizeDao;

	public ResponseEntity<CategoryResponse> getAllCategories() {
		CategoryResponse response = new CategoryResponse();

		List<Category> categories = this.categoryDao.findAll();

		if (CollectionUtils.isEmpty(categories)) {
			response.setResponseMessage("Product Categories not found");
			response.setSuccess(false);

			return new ResponseEntity<CategoryResponse>(response, HttpStatus.OK);
		}

		response.setCategories(categories);
		response.setResponseMessage("Categories fetched successful!!!");
		response.setSuccess(true);

		return new ResponseEntity<CategoryResponse>(response, HttpStatus.OK);
	}

	public ResponseEntity<CommonApiResponse> add(Category category) {
		CommonApiResponse response = new CommonApiResponse();

		if (category == null) {
			response.setResponseMessage("bad request - missing input");
			response.setSuccess(true);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		Category savedCategory = categoryDao.save(category);

		if (savedCategory == null) {
			throw new CategorySaveFailedException("Failed to save the Category");
		}

		else {
			response.setResponseMessage("Category added successful");
			response.setSuccess(true);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.OK);
		}

	}

	public ResponseEntity<CommonApiResponse> addCategorySize(CategorySize categorySize) {
		CommonApiResponse response = new CommonApiResponse();

		if (categorySize.getCategoryId() == 0) {
			response.setResponseMessage("bad request - missing category id");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		Category category = this.categoryDao.findById(categorySize.getCategoryId()).orElse(null);

		if (category == null) {
			response.setResponseMessage("Category not found!!");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		// Validation: Check if size already exists for this category
		boolean exists = categorySizeDao.existsByCategory_IdAndSize(categorySize.getCategoryId(), categorySize.getSize());

		if (exists) {
			response.setResponseMessage("Size '" + categorySize.getSize() + "' already exists for this category");
			response.setSuccess(false);
			return ResponseEntity.badRequest().body(response);
		}

		categorySize.setCategory(category);
		// Save if not exists
		categorySizeDao.save(categorySize);

		response.setResponseMessage("Category size added successfully");
		response.setSuccess(true);
		return ResponseEntity.ok(response);
	}

	public ResponseEntity<?> getSizesByCategory(int categoryId) {
		return ResponseEntity.ok(categorySizeDao.findByCategory_Id(categoryId));
	}

}
