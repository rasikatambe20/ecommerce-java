package com.ecommerce.clothing.resource;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import com.ecommerce.clothing.dao.CartDao;
import com.ecommerce.clothing.dao.CategorySizeDao;
import com.ecommerce.clothing.dao.ProductDao;
import com.ecommerce.clothing.dao.UserDao;
import com.ecommerce.clothing.dto.AddToCartRequest;
import com.ecommerce.clothing.dto.CartDataResponse;
import com.ecommerce.clothing.dto.CartResponse;
import com.ecommerce.clothing.dto.CommonApiResponse;
import com.ecommerce.clothing.dto.GuestCart;
import com.ecommerce.clothing.dto.GuestCartAddRequest;
import com.ecommerce.clothing.exception.CartSaveFailedException;
import com.ecommerce.clothing.model.Cart;
import com.ecommerce.clothing.model.CategorySize;
import com.ecommerce.clothing.model.Product;
import com.ecommerce.clothing.model.User;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class CartResource {

	@Autowired
	private CartDao cartDao;

	@Autowired
	private CategorySizeDao categorySizeDao;

	@Autowired
	private UserDao userDao;

	@Autowired
	private ProductDao productDao;

	ObjectMapper objectMapper = new ObjectMapper();

	public ResponseEntity<CommonApiResponse> add(AddToCartRequest addToCartRequest) {
		CommonApiResponse response = new CommonApiResponse();

		if (addToCartRequest == null) {
			response.setResponseMessage("bad request - missing request");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		if (!AddToCartRequest.validateAddToCartRequest(addToCartRequest)) {
			response.setResponseMessage("bad request - missing field");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		Optional<User> optionalUser = userDao.findById(addToCartRequest.getUserId());
		User user = null;
		if (optionalUser.isPresent()) {
			user = optionalUser.get();
		}

		if (user == null) {
			response.setResponseMessage("bad request - user not found");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		Optional<Product> optionalProduct = productDao.findById(addToCartRequest.getProductId());
		Product product = null;
		if (optionalProduct.isPresent()) {
			product = optionalProduct.get();
		}

		if (product == null) {
			response.setResponseMessage("bad request - product not found");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		CategorySize size = this.categorySizeDao.findById(addToCartRequest.getCategorySizeId()).orElse(null);

		if (size == null) {
			response.setResponseMessage("bad request - size not found");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		Cart cart = new Cart();
		cart.setProduct(product);
		cart.setQuantity(addToCartRequest.getQuantity());
		cart.setUser(user);
		cart.setCategorySize(size);

		Cart addedCart = cartDao.save(cart);

		if (addedCart == null) {
			throw new CartSaveFailedException("Failed to Save the Cart");
		}

		response.setResponseMessage("Cart added successful!!!");
		response.setSuccess(true);

		return new ResponseEntity<CommonApiResponse>(response, HttpStatus.OK);
	}

	public ResponseEntity<CartResponse> getMyCart(int userId) {
		CartResponse response = new CartResponse();

		List<CartDataResponse> cartDatas = new ArrayList<>();

		if (userId == 0) {
			response.setResponseMessage("missing input user id");
			response.setSuccess(false);

			return new ResponseEntity<CartResponse>(response, HttpStatus.BAD_REQUEST);
		}

		User user = null;

		Optional<User> optional = userDao.findById(userId);

		if (optional.isPresent()) {
			user = optional.get();
		}

		if (user == null) {
			response.setResponseMessage("user not found");
			response.setSuccess(false);

			return new ResponseEntity<CartResponse>(response, HttpStatus.BAD_REQUEST);
		}

		List<Cart> userCarts = cartDao.findByUser_id(userId);

		if (CollectionUtils.isEmpty(userCarts)) {
			response.setResponseMessage("User carts not found!!!");
			response.setSuccess(false);

			return new ResponseEntity<CartResponse>(response, HttpStatus.OK);
		}

		double totalCartPrice = 0;

		for (Cart cart : userCarts) {
			CartDataResponse cartData = new CartDataResponse();
			cartData.setCartId(cart.getId());
			cartData.setProductDescription(cart.getProduct().getDescription());
			cartData.setProductName(cart.getProduct().getTitle());
			cartData.setProductImage(cart.getProduct().getImageName());
			cartData.setQuantity(cart.getQuantity());
			cartData.setProductId(cart.getProduct().getId());
			cartData.setSize(cart.getCategorySize().getSize());
			cartData.setPrice(cart.getProduct().getPrice());
			cartData.setCategoryId(cart.getProduct().getCategory().getId());

			cartDatas.add(cartData);

			double productPrice = Double.parseDouble(cart.getProduct().getPrice().toString());

			totalCartPrice = totalCartPrice + (cart.getQuantity() * productPrice);

		}

		response.setTotalCartPrice(String.valueOf(totalCartPrice));
		response.setCartData(cartDatas);
		response.setResponseMessage("User cart fetched success!!!");
		response.setSuccess(true);

		return new ResponseEntity<CartResponse>(response, HttpStatus.OK);
	}

	public ResponseEntity<CommonApiResponse> removeCartItem(int cartId) {
		CommonApiResponse response = new CommonApiResponse();

		if (cartId == 0) {
			response.setResponseMessage("bad request - missing input");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		Optional<Cart> optionalCart = this.cartDao.findById(cartId);
		Cart cart = new Cart();

		if (optionalCart.isPresent()) {
			cart = optionalCart.get();
		}

		if (cart == null) {
			response.setResponseMessage("Cart not found!!!");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		try {
			this.cartDao.delete(cart);
		} catch (Exception e) {
			response.setResponseMessage("Failed to delete Cart!!!");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		response.setResponseMessage("product deleted from Cart Successfull!!!");
		response.setSuccess(true);

		return new ResponseEntity<CommonApiResponse>(response, HttpStatus.OK);
	}

	public ResponseEntity<CommonApiResponse> guestCartAdd(GuestCartAddRequest addToCartRequest) {
		CommonApiResponse response = new CommonApiResponse();

		if (addToCartRequest == null) {
			response.setResponseMessage("bad request - missing request");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		if (addToCartRequest.getUserId() == 0) {
			response.setResponseMessage("bad request - user id missing");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		Optional<User> optionalUser = userDao.findById(addToCartRequest.getUserId());
		User user = null;
		if (optionalUser.isPresent()) {
			user = optionalUser.get();
		}

		if (user == null) {
			response.setResponseMessage("bad request - user not found");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		for (GuestCart gcart : addToCartRequest.getCarts()) {

			Optional<Product> optionalProduct = productDao.findById(gcart.getProductId());
			Product product = null;
			if (optionalProduct.isPresent()) {
				product = optionalProduct.get();
			}

			if (product == null) {
				continue;
			}

			CategorySize size = this.categorySizeDao.findById(gcart.getCategorySizeId()).orElse(null);

			if (size == null) {
				continue;
			}

			Cart cart = new Cart();
			cart.setProduct(product);
			cart.setQuantity(gcart.getQuantity());
			cart.setUser(user);
			cart.setCategorySize(size);

			Cart addedCart = cartDao.save(cart);

			if (addedCart == null) {
				continue;
			}
		}

		response.setResponseMessage("Guest Cart added successful!!!");
		response.setSuccess(true);

		return new ResponseEntity<CommonApiResponse>(response, HttpStatus.OK);
	}

	public ResponseEntity<CartResponse> incrementCartQuantity(int userId, int cartId) {
		CartResponse response = new CartResponse();

		if (userId == 0 || cartId == 0) {
			response.setResponseMessage("bad request - missing input");
			response.setSuccess(false);
			return new ResponseEntity<CartResponse>(response, HttpStatus.BAD_REQUEST);
		}

		// validate user
		Optional<User> optionalUser = userDao.findById(userId);
		if (!optionalUser.isPresent()) {
			response.setResponseMessage("user not found");
			response.setSuccess(false);
			return new ResponseEntity<CartResponse>(response, HttpStatus.BAD_REQUEST);
		}

		// validate cart
		Optional<Cart> optionalCart = cartDao.findById(cartId);
		if (!optionalCart.isPresent()) {
			response.setResponseMessage("cart item not found");
			response.setSuccess(false);
			return new ResponseEntity<CartResponse>(response, HttpStatus.BAD_REQUEST);
		}

		Cart cart = optionalCart.get();

		// ensure cart belongs to user
		if (cart.getUser() == null || cart.getUser().getId() != userId) {
			response.setResponseMessage("cart item does not belong to user");
			response.setSuccess(false);
			return new ResponseEntity<CartResponse>(response, HttpStatus.BAD_REQUEST);
		}

		// increment quantity
		try {
			int newQty = cart.getQuantity() + 1;
			cart.setQuantity(newQty);
			cartDao.save(cart);
		} catch (Exception e) {
			response.setResponseMessage("failed to update cart quantity");
			response.setSuccess(false);
			return new ResponseEntity<CartResponse>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		// build response (same as getMyCart)
		List<Cart> userCarts = cartDao.findByUser_id(userId);
		if (CollectionUtils.isEmpty(userCarts)) {
			response.setResponseMessage("User carts not found!!!");
			response.setSuccess(false);
			return new ResponseEntity<CartResponse>(response, HttpStatus.OK);
		}

		List<CartDataResponse> cartDatas = new ArrayList<>();
		double totalCartPrice = 0;

		for (Cart c : userCarts) {
			CartDataResponse cartData = new CartDataResponse();
			cartData.setCartId(c.getId());
			cartData.setProductDescription(c.getProduct().getDescription());
			cartData.setProductName(c.getProduct().getTitle());
			cartData.setProductImage(c.getProduct().getImageName());
			cartData.setQuantity(c.getQuantity());
			cartData.setProductId(c.getProduct().getId());
			cartData.setSize(c.getCategorySize().getSize());
			cartData.setPrice(c.getProduct().getPrice());
			cartData.setCategoryId(cart.getProduct().getCategory().getId());
			cartDatas.add(cartData);

			double productPrice = Double.parseDouble(c.getProduct().getPrice().toString());
			totalCartPrice = totalCartPrice + (c.getQuantity() * productPrice);
		}

		response.setTotalCartPrice(String.valueOf(totalCartPrice));
		response.setCartData(cartDatas);
		response.setResponseMessage("Cart quantity incremented successfully");
		response.setSuccess(true);

		return new ResponseEntity<CartResponse>(response, HttpStatus.OK);
	}

	public ResponseEntity<CartResponse> decrementCartQuantity(int userId, int cartId) {
		CartResponse response = new CartResponse();

		if (userId == 0 || cartId == 0) {
			response.setResponseMessage("bad request - missing input");
			response.setSuccess(false);
			return new ResponseEntity<CartResponse>(response, HttpStatus.BAD_REQUEST);
		}

		// validate user
		Optional<User> optionalUser = userDao.findById(userId);
		if (!optionalUser.isPresent()) {
			response.setResponseMessage("user not found");
			response.setSuccess(false);
			return new ResponseEntity<CartResponse>(response, HttpStatus.BAD_REQUEST);
		}

		// validate cart
		Optional<Cart> optionalCart = cartDao.findById(cartId);
		if (!optionalCart.isPresent()) {
			response.setResponseMessage("cart item not found");
			response.setSuccess(false);
			return new ResponseEntity<CartResponse>(response, HttpStatus.BAD_REQUEST);
		}

		Cart cart = optionalCart.get();

		// ensure cart belongs to user
		if (cart.getUser() == null || cart.getUser().getId() != userId) {
			response.setResponseMessage("cart item does not belong to user");
			response.setSuccess(false);
			return new ResponseEntity<CartResponse>(response, HttpStatus.BAD_REQUEST);
		}

		try {
			int newQty = cart.getQuantity() - 1;

			if (newQty <= 0) {
				// remove the cart item entirely
				cartDao.delete(cart);
			} else {
				cart.setQuantity(newQty);
				cartDao.save(cart);
			}
		} catch (Exception e) {
			response.setResponseMessage("failed to update cart quantity");
			response.setSuccess(false);
			return new ResponseEntity<CartResponse>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		// build response (same as getMyCart)
		List<Cart> userCarts = cartDao.findByUser_id(userId);
		if (CollectionUtils.isEmpty(userCarts)) {
			response.setResponseMessage("User carts not found!!!");
			response.setSuccess(false);
			return new ResponseEntity<CartResponse>(response, HttpStatus.OK);
		}

		List<CartDataResponse> cartDatas = new ArrayList<>();
		double totalCartPrice = 0;

		for (Cart c : userCarts) {
			CartDataResponse cartData = new CartDataResponse();
			cartData.setCartId(c.getId());
			cartData.setProductDescription(c.getProduct().getDescription());
			cartData.setProductName(c.getProduct().getTitle());
			cartData.setProductImage(c.getProduct().getImageName());
			cartData.setQuantity(c.getQuantity());
			cartData.setProductId(c.getProduct().getId());
			cartData.setSize(c.getCategorySize().getSize());
			cartData.setPrice(c.getProduct().getPrice());
			cartData.setCategoryId(cart.getProduct().getCategory().getId());
			cartDatas.add(cartData);

			double productPrice = Double.parseDouble(c.getProduct().getPrice().toString());
			totalCartPrice = totalCartPrice + (c.getQuantity() * productPrice);
		}

		response.setTotalCartPrice(String.valueOf(totalCartPrice));
		response.setCartData(cartDatas);
		response.setResponseMessage("Cart quantity updated successfully");
		response.setSuccess(true);

		return new ResponseEntity<CartResponse>(response, HttpStatus.OK);
	}

}
