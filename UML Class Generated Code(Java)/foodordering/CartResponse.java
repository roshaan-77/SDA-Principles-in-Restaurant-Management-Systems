package com.foodordering;

import java.math.BigDecimal;
import java.util.List;

class CartResponse {
	private Integer _cartId;
	private Integer _customerId;
	private BigDecimal _totalAmount;
	private java.util.Vector<CartItemResponse> _cartItems;

	public CartResponse() {
		throw new UnsupportedOperationException();
	}

	public java.util.List<CartItemResponse> getCartItems() {
		throw new UnsupportedOperationException();
	}

	public void setCartItems(java.util.List<CartItemResponse> aCartItems) {
		throw new UnsupportedOperationException();
	}

	public void setCartId(Integer aCartId) {
		this._cartId = aCartId;
	}

	public Integer getCartId() {
		return this._cartId;
	}

	public void setCustomerId(Integer aCustomerId) {
		this._customerId = aCustomerId;
	}

	public Integer getCustomerId() {
		return this._customerId;
	}

	public void setTotalAmount(BigDecimal aTotalAmount) {
		this._totalAmount = aTotalAmount;
	}

	public BigDecimal getTotalAmount() {
		return this._totalAmount;
	}
}