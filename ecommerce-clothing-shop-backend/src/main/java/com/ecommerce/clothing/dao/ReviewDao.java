package com.ecommerce.clothing.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.clothing.model.Product;
import com.ecommerce.clothing.model.Review;

@Repository
public interface ReviewDao extends JpaRepository<Review, Integer> {

	List<Review> findByProductIn(List<Product> products);

}
