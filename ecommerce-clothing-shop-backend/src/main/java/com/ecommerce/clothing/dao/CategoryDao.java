package com.ecommerce.clothing.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ecommerce.clothing.model.Category;

public interface CategoryDao extends JpaRepository<Category, Integer> {

}
