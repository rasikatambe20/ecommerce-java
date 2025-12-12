package com.ecommerce.clothing.dao;

import com.ecommerce.clothing.model.CategorySize;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategorySizeDao extends JpaRepository<CategorySize, Integer> {

	// correct way: navigate into Category -> id
	List<CategorySize> findByCategory_Id(int categoryId);

	boolean existsByCategory_IdAndSize(int categoryId, String size);

}
