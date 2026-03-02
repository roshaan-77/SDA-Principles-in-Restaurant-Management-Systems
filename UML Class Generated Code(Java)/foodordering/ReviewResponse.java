package com.foodordering;

import java.util.Date;

class ReviewResponse {
	private Integer _reviewId;
	private Integer _customerId;
	private String _customerName;
	private Integer _itemId;
	private String _itemName;
	private Integer _rating;
	private String _comment;
	private Date _reviewDate;
	/**
	 * Relationships to entities
	 */
	private Review _reviewEntity;
	private Customer _customer;
	private MenuItem _menuItem;
	private OrderHeader _order;

	public ReviewResponse() {
		throw new UnsupportedOperationException();
	}

	public void setReviewId(Integer aReviewId) {
		this._reviewId = aReviewId;
	}

	public Integer getReviewId() {
		return this._reviewId;
	}

	public void setCustomerId(Integer aCustomerId) {
		this._customerId = aCustomerId;
	}

	public Integer getCustomerId() {
		return this._customerId;
	}

	public void setCustomerName(String aCustomerName) {
		this._customerName = aCustomerName;
	}

	public String getCustomerName() {
		return this._customerName;
	}

	public void setItemId(Integer aItemId) {
		this._itemId = aItemId;
	}

	public Integer getItemId() {
		return this._itemId;
	}

	public void setItemName(String aItemName) {
		this._itemName = aItemName;
	}

	public String getItemName() {
		return this._itemName;
	}

	public void setRating(Integer aRating) {
		this._rating = aRating;
	}

	public Integer getRating() {
		return this._rating;
	}

	public void setComment(String aComment) {
		this._comment = aComment;
	}

	public String getComment() {
		return this._comment;
	}

	public void setReviewDate(Date aReviewDate) {
		this._reviewDate = aReviewDate;
	}

	public Date getReviewDate() {
		return this._reviewDate;
	}

	public void setReviewEntity(Review aReviewEntity) {
		this._reviewEntity = aReviewEntity;
	}

	public Review getReviewEntity() {
		return this._reviewEntity;
	}

	public void setCustomer(Customer aCustomer) {
		this._customer = aCustomer;
	}

	public Customer getCustomer() {
		return this._customer;
	}

	public void setMenuItem(MenuItem aMenuItem) {
		this._menuItem = aMenuItem;
	}

	public MenuItem getMenuItem() {
		return this._menuItem;
	}

	public void setOrder(OrderHeader aOrder) {
		this._order = aOrder;
	}

	public OrderHeader getOrder() {
		return this._order;
	}
}