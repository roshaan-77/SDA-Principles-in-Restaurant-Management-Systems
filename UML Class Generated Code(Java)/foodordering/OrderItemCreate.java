package com.foodordering;

import java.math.BigDecimal;

class OrderItemCreate {
	private Integer _itemId;
	private Integer _quantity;
	private BigDecimal _priceAtOrder;

	public OrderItemCreate() {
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

	public void setPriceAtOrder(BigDecimal aPriceAtOrder) {
		this._priceAtOrder = aPriceAtOrder;
	}

	public BigDecimal getPriceAtOrder() {
		return this._priceAtOrder;
	}
}