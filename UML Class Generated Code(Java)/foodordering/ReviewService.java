package com.foodordering;

import java.util.List;

class ReviewService {
	private DatabaseModule _database;
	private AuthModule _authModule;
	/**
	 * DTOs used by this service
	 */
	private ReviewCreate _reviewCreateDto;
	private ReviewResponse _reviewResponseDto;

	public ReviewService() {
		throw new UnsupportedOperationException();
	}

	public ReviewResponse createReview(ReviewCreate aReview, int aCustomerId) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<ReviewResponse> getReviewsByItem(int aItemId) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<ReviewResponse> getReviewsByCustomer(int aCustomerId) {
		throw new UnsupportedOperationException();
	}

	public ReviewResponse updateReview(int aReviewId, ReviewCreate aReview, int aCustomerId) {
		throw new UnsupportedOperationException();
	}

	public void deleteReview(int aReviewId, int aCustomerId) {
		throw new UnsupportedOperationException();
	}

	public void setDatabase(DatabaseModule aDatabase) {
		this._database = aDatabase;
	}

	public DatabaseModule getDatabase() {
		return this._database;
	}

	public void setAuthModule(AuthModule aAuthModule) {
		this._authModule = aAuthModule;
	}

	public AuthModule getAuthModule() {
		return this._authModule;
	}

	public void setReviewCreateDto(ReviewCreate aReviewCreateDto) {
		this._reviewCreateDto = aReviewCreateDto;
	}

	public ReviewCreate getReviewCreateDto() {
		return this._reviewCreateDto;
	}

	public void setReviewResponseDto(ReviewResponse aReviewResponseDto) {
		this._reviewResponseDto = aReviewResponseDto;
	}

	public ReviewResponse getReviewResponseDto() {
		return this._reviewResponseDto;
	}
}