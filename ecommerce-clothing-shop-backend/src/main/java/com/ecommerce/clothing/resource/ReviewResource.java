package com.ecommerce.clothing.resource;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import com.ecommerce.clothing.dao.ProductDao;
import com.ecommerce.clothing.dao.ReviewDao;
import com.ecommerce.clothing.dao.UserDao;
import com.ecommerce.clothing.dto.AddReviewRequest;
import com.ecommerce.clothing.dto.CommonApiResponse;
import com.ecommerce.clothing.dto.ProductReviewResponseDto;
import com.ecommerce.clothing.exception.ReviewSaveFailedException;
import com.ecommerce.clothing.model.Product;
import com.ecommerce.clothing.model.Review;
import com.ecommerce.clothing.model.User;

@Component
public class ReviewResource {

	private final Logger LOG = LoggerFactory.getLogger(ProductResource.class);

	@Autowired
	private ProductDao productDao;

	@Autowired
	private UserDao userDao;

	@Autowired
	private ReviewDao reviewDao;

	public ResponseEntity<CommonApiResponse> addReview(AddReviewRequest request) {

		LOG.info("request received for adding product review");

		CommonApiResponse response = new CommonApiResponse();

		if (request == null || request.getUserId() == 0 || request.getProductId() == 0 || request.getStar() == 0
				|| request.getReview() == null) {
			response.setResponseMessage("missing input");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		User user = this.userDao.findById(request.getUserId()).orElse(null);

		if (user == null) {
			response.setResponseMessage("user not found");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		Product product = this.productDao.findById(request.getProductId()).get();

		if (product == null) {
			response.setResponseMessage("product not found");
			response.setSuccess(false);

			return new ResponseEntity<CommonApiResponse>(response, HttpStatus.BAD_REQUEST);
		}

		Review review = new Review();
		review.setProduct(product);
		review.setReview(request.getReview());
		review.setStar(request.getStar());
		review.setUser(user);

		Review addedReview = this.reviewDao.save(review);

		if (addedReview == null) {
			throw new ReviewSaveFailedException("Failed to save the review");
		}

		response.setResponseMessage("product review added successful");
		response.setSuccess(true);

		return new ResponseEntity<CommonApiResponse>(response, HttpStatus.OK);
	}

	public ResponseEntity<ProductReviewResponseDto> fetchProductReviews(int productId) {

		LOG.info("request received for fetching the product reviews");

		ProductReviewResponseDto response = new ProductReviewResponseDto();

		if (productId == 0) {
			response.setResponseMessage("product id missing");
			response.setSuccess(false);

			return new ResponseEntity<ProductReviewResponseDto>(response, HttpStatus.BAD_REQUEST);
		}

		Product product = this.productDao.findById(productId).orElse(null);

		if (product == null) {
			response.setResponseMessage("product not found");
			response.setSuccess(false);

			return new ResponseEntity<ProductReviewResponseDto>(response, HttpStatus.BAD_REQUEST);
		}

		List<Review> reviews = this.reviewDao.findByProductIn(Arrays.asList(product));

		if (CollectionUtils.isEmpty(reviews)) {
			response.setResponseMessage("No product reviews yet");
			response.setSuccess(false);

			return new ResponseEntity<ProductReviewResponseDto>(response, HttpStatus.OK);
		}

		double averageRating = averageProductRating(reviews);

		response.setReviews(reviews);
		response.setAverageRating(averageRating);
		response.setResponseMessage("product reviews fetched");
		response.setSuccess(true);

		return new ResponseEntity<ProductReviewResponseDto>(response, HttpStatus.OK);
	}

	private double averageProductRating(List<Review> reviews) {

		int totalReviews = reviews.size();

		if (totalReviews == 0) {
			return 0.0;
		}

		// Calculate the sum of all the ratings
		int sum = 0;

		for (Review review : reviews) {
			sum += review.getStar();
		}

		// Calculate the average rating
		double averageRating = (double) sum / totalReviews;

		// Format the average rating to one decimal place
		DecimalFormat df = new DecimalFormat("#.#");
		averageRating = Double.parseDouble(df.format(averageRating));

		return averageRating;
	}

}
