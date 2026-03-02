package com.foodordering;

import java.util.Date;
import java.util.List;

class Cart {
	private Integer _cartId;
	private Integer _customerId;
	private Date _createdAt;
	private Date _updatedAt;
	/**
	 * Relationships
	 */
	private Customer _customer;
	private java.util.Vector<CartItem> _cartItems;

	public Cart() {
		throw new UnsupportedOperationException();
	}

	public java.util.List<CartItem> getCartItems() {
		throw new UnsupportedOperationException();
	}

	public void setCartItems(java.util.List<CartItem> aCartItems) {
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

	public void setCreatedAt(Date aCreatedAt) {
		this._createdAt = aCreatedAt;
	}

	public Date getCreatedAt() {
		return this._createdAt;
	}

	public void setUpdatedAt(Date aUpdatedAt) {
		this._updatedAt = aUpdatedAt;
	}

	public Date getUpdatedAt() {
		return this._updatedAt;
	}

	public void setCustomer(Customer aCustomer) {
		this._customer = aCustomer;
	}

	public Customer getCustomer() {
		return this._customer;
	}
}