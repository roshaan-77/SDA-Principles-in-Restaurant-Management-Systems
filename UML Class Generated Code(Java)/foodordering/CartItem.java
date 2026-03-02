package com.foodordering;

import java.util.Date;

class CartItem {
	private Integer _cartItemId;
	private Integer _cartId;
	private Integer _itemId;
	private Integer _quantity;
	private Date _createdAt;
	private Date _updatedAt;
	/**
	 * Relationships
	 */
	private Cart _cart;
	private MenuItem _menuItem;

	public CartItem() {
		throw new UnsupportedOperationException();
	}

	public void setCartItemId(Integer aCartItemId) {
		this._cartItemId = aCartItemId;
	}

	public Integer getCartItemId() {
		return this._cartItemId;
	}

	public void setCartId(Integer aCartId) {
		this._cartId = aCartId;
	}

	public Integer getCartId() {
		return this._cartId;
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

	public void setCart(Cart aCart) {
		this._cart = aCart;
	}

	public Cart getCart() {
		return this._cart;
	}

	public void setMenuItem(MenuItem aMenuItem) {
		this._menuItem = aMenuItem;
	}

	public MenuItem getMenuItem() {
		return this._menuItem;
	}
}