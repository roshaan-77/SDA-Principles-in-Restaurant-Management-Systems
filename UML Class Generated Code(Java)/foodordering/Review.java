package com.foodordering;

import java.util.Date;

class Review {
	private Integer _reviewId;
	private Integer _customerId;
	private Integer _orderId;
	private Integer _itemId;
	private Integer _rating;
	private String _comment;
	private Date _reviewDate;
	private Date _createdAt;
	/**
	 * Relationships
	 */
	private Customer _customer;
	private MenuItem _menuItem;
	private OrderHeader _order;

	public Review() {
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

	public void setOrderId(Integer aOrderId) {
		this._orderId = aOrderId;
	}

	public Integer getOrderId() {
		return this._orderId;
	}

	public void setItemId(Integer aItemId) {
		this._itemId = aItemId;
	}

	public Integer getItemId() {
		return this._itemId;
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

	public void setCreatedAt(Date aCreatedAt) {
		this._createdAt = aCreatedAt;
	}

	public Date getCreatedAt() {
		return this._createdAt;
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