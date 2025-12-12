package com.ecommerce.clothing.resource;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.clothing.dao.ProductDao;
import com.ecommerce.clothing.dao.WishlistDao;
import com.ecommerce.clothing.dto.CommonApiResponse;
import com.ecommerce.clothing.dto.GuestWishlistAddRequest;
import com.ecommerce.clothing.dto.WishlistRequestDto;
import com.ecommerce.clothing.dto.WishlistResponse;
import com.ecommerce.clothing.model.Product;
import com.ecommerce.clothing.model.Wishlist;
import com.ecommerce.clothing.utility.Constants.ProductStatus;

@Component
public class WishlistResource {

	@Autowired
	private WishlistDao wishlistDao;

	@Autowired
	private ProductDao productDao;

	/**
	 * Add product to wishlist (no quantity). Prevent duplicate entries. Keeps
	 * existing behavior: if already present (ACTIVE), returns "Product already in
	 * wishlist".
	 */
	public ResponseEntity<CommonApiResponse> add(WishlistRequestDto request) {
		CommonApiResponse resp = new CommonApiResponse();

		// basic validation
		if (request == null || request.getUserId() == null || request.getUserId() <= 0 || request.getProductId() == null
				|| request.getProductId() <= 0) {
			resp.setSuccess(false);
			resp.setResponseMessage("Invalid request data");
			return ResponseEntity.ok(resp);
		}

		// check product exists
		Optional<Product> maybeProduct = productDao.findById(request.getProductId());
		if (!maybeProduct.isPresent()) {
			resp.setSuccess(false);
			resp.setResponseMessage("Product not found");
			return ResponseEntity.ok(resp);
		}

		// avoid duplicate: check existing active entry for this user+product
		List<Wishlist> userList = wishlistDao.findByUserId(request.getUserId());
		if (userList != null) {
			for (Wishlist w : userList) {
				if (w != null && w.getProduct() != null && w.getProduct().getId() != 0
						&& Objects.equals(w.getProduct().getId(), request.getProductId())
						&& ProductStatus.ACTIVE.value().equalsIgnoreCase(w.getStatus())) {
					// already exists
					resp.setSuccess(true);
					resp.setResponseMessage("Product already in wishlist");
					return ResponseEntity.ok(resp);
				}
			}
		}

		// create new wishlist entry
		Wishlist newEntry = new Wishlist();
		newEntry.setUserId(request.getUserId());
		newEntry.setProduct(maybeProduct.get());
		newEntry.setCreatedAt(String.valueOf(System.currentTimeMillis()));
		newEntry.setStatus(ProductStatus.ACTIVE.value());

		wishlistDao.save(newEntry);

		resp.setSuccess(true);
		resp.setResponseMessage("Added to wishlist");
		return ResponseEntity.ok(resp);
	}

	/**
	 * Fetch wishlist for a user (only ACTIVE items)
	 */
	public ResponseEntity<WishlistResponse> getUserWishlist(int userId) {
		WishlistResponse resp = new WishlistResponse();
		resp.setSuccess(false);
		resp.setResponseMessage("No wishlist found");

		if (userId <= 0) {
			resp.setSuccess(false);
			resp.setResponseMessage("Invalid userId");
			return ResponseEntity.ok(resp);
		}

		List<Wishlist> all = wishlistDao.findByUserId(userId);
		List<Wishlist> active = new ArrayList<>();
		if (all != null) {
			for (Wishlist w : all) {
				if (w != null && ProductStatus.ACTIVE.value().equalsIgnoreCase(w.getStatus())) {
					active.add(w);
				}
			}
		}

		resp.setWishlist(active);
		resp.setSuccess(true);
		resp.setResponseMessage("Fetched wishlist");
		return ResponseEntity.ok(resp);
	}

	/**
	 * Soft-remove wishlist item by id (set status = Deactivated)
	 */
	@Transactional
	public ResponseEntity<CommonApiResponse> removeWishlistItem(int wishlistId) {
		CommonApiResponse resp = new CommonApiResponse();

		if (wishlistId <= 0) {
			resp.setSuccess(false);
			resp.setResponseMessage("Invalid wishlistId");
			return ResponseEntity.ok(resp);
		}

		Optional<Wishlist> maybe = wishlistDao.findById(wishlistId);
		if (!maybe.isPresent()) {
			resp.setSuccess(false);
			resp.setResponseMessage("Wishlist item not found");
			return ResponseEntity.ok(resp);
		}

		Wishlist w = maybe.get();
		// soft delete using constant
		w.setStatus(ProductStatus.DEACTIVATED.value());
		wishlistDao.save(w);

		resp.setSuccess(true);
		resp.setResponseMessage("Removed from wishlist");
		return ResponseEntity.ok(resp);
	}

	@Transactional
	public ResponseEntity<CommonApiResponse> guestAdd(GuestWishlistAddRequest request) {
	    CommonApiResponse resp = new CommonApiResponse();

	    // basic validation
	    if (request == null || request.getUserId() == null || request.getUserId() <= 0) {
	        resp.setSuccess(false);
	        resp.setResponseMessage("Invalid request: userId required");
	        return ResponseEntity.ok(resp);
	    }

	    List<WishlistRequestDto> list = request.getWishlists();
	    if (list == null || list.isEmpty()) {
	        resp.setSuccess(false);
	        resp.setResponseMessage("No wishlist items provided");
	        return ResponseEntity.ok(resp);
	    }

	    int userId = request.getUserId();
	    int added = 0;
	    int skipped = 0;
	    List<String> errors = new ArrayList<>();

	    for (WishlistRequestDto dto : list) {
	        if (dto == null || dto.getProductId() == null || dto.getProductId() <= 0) {
	            skipped++;
	            continue;
	        }

	        Integer productId = dto.getProductId();

	        try {
	            // check existing active wishlist entry for this user+product
	            Optional<Wishlist> existing = wishlistDao.findByUserIdAndProduct_Id(userId, productId);

	            if (existing.isPresent() && existing.get().getStatus() != null
	                    && "ACTIVE".equalsIgnoreCase(existing.get().getStatus())) {
	                // already active -> skip
	                skipped++;
	                continue;
	            }

	            // verify product exists
	            Optional<Product> maybeProduct = productDao.findById(productId);
	            if (!maybeProduct.isPresent()) {
	                errors.add("Product not found: " + productId);
	                continue;
	            }

	            // create new or reactivate existing
	            Wishlist entry = existing.orElseGet(Wishlist::new);
	            entry.setUserId(userId);
	            entry.setProduct(maybeProduct.get());
	            entry.setCreatedAt(String.valueOf(System.currentTimeMillis()));
	            entry.setStatus("ACTIVE");

	            wishlistDao.save(entry);
	            added++;

	        } catch (Exception ex) {
	            errors.add("Failed to add productId=" + productId + ": " + ex.getMessage());
	        }
	    }

	    resp.setSuccess(true);
	    String message = String.format("Processed wishlist: added=%d, skipped=%d", added, skipped);
	    if (!errors.isEmpty()) {
	        message = message + "; errors=" + String.join("; ", errors);
	    }
	    resp.setResponseMessage(message);

	    return ResponseEntity.ok(resp);
	}


}
