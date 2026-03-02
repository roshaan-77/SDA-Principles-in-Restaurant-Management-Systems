package com.foodordering;

class ReviewCreate {
	private Integer _orderId;
	private Integer _itemId;
	private Integer _rating;
	private String _comment;

	public ReviewCreate() {
		throw new UnsupportedOperationException();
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
}