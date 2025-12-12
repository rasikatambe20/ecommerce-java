package com.ecommerce.clothing.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.clothing.model.Wishlist;

@Repository
public interface WishlistDao extends JpaRepository<Wishlist, Integer> {

	List<Wishlist> findByUserId(Integer userId);

	Optional<Wishlist> findByUserIdAndProduct_Id(int userId, Integer productId);

}
