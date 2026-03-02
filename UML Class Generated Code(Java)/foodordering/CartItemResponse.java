package com.foodordering;

import java.math.BigDecimal;

class CartItemResponse {
	private Integer _cartItemId;
	private Integer _cartId;
	private Integer _itemId;
	private String _itemName;
	private BigDecimal _itemPrice;
	private String _itemImageUrl;
	private Integer _quantity;
	private BigDecimal _subtotal;
	/**
	 * Relationships to entities
	 */
	private CartItem _cartItemEntity;
	private Cart _cart;
	private MenuItem _menuItem;

	public CartItemResponse() {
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

	public void setItemName(String aItemName) {
		this._itemName = aItemName;
	}

	public String getItemName() {
		return this._itemName;
	}

	public void setItemPrice(BigDecimal aItemPrice) {
		this._itemPrice = aItemPrice;
	}

	public BigDecimal getItemPrice() {
		return this._itemPrice;
	}

	public void setItemImageUrl(String aItemImageUrl) {
		this._itemImageUrl = aItemImageUrl;
	}

	public String getItemImageUrl() {
		return this._itemImageUrl;
	}

	public void setQuantity(Integer aQuantity) {
		this._quantity = aQuantity;
	}

	public Integer getQuantity() {
		return this._quantity;
	}

	public void setSubtotal(BigDecimal aSubtotal) {
		this._subtotal = aSubtotal;
	}

	public BigDecimal getSubtotal() {
		return this._subtotal;
	}

	public void setCartItemEntity(CartItem aCartItemEntity) {
		this._cartItemEntity = aCartItemEntity;
	}

	public CartItem getCartItemEntity() {
		return this._cartItemEntity;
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