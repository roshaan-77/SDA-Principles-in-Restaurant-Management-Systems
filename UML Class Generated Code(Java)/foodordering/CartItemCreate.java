package com.foodordering;

class CartItemCreate {
	private Integer _itemId;
	private Integer _quantity;

	public CartItemCreate() {
		throw new UnsupportedOperationException();
	}

	public void setItemId(Integer aItemId) {
		this._itemId = aItemId;
	}

	public Integer getItemId() {
		return this._itemId;
	}

	public void setQuantity(Integer aQuantity) {
		this._quantity = aQuantity;
	}

	public Integer getQuantity() {
		return this._quantity;
	}
}