package com.foodordering;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

class MenuItem {
	private Integer _itemId;
	private String _itemName;
	private String _description;
	private BigDecimal _price;
	private String _imageUrl;
	private Integer _categoryId;
	private String _cuisine;
	private Boolean _isAvailable;
	private Integer _stockQuantity;
	private Date _createdAt;
	/**
	 * Relationships
	 */
	private MenuCategory _category;
	private java.util.Vector<OrderItem> _orderItems;
	private java.util.Vector<CartItem> _cartItems;
	private java.util.Vector<Review> _reviews;
	private Inventory _inventory;

	public MenuItem() {
		throw new UnsupportedOperationException();
	}

	public java.util.List<OrderItem> getOrderItems() {
		throw new UnsupportedOperationException();
	}

	public void setOrderItems(java.util.List<OrderItem> aOrderItems) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<CartItem> getCartItems() {
		throw new UnsupportedOperationException();
	}

	public void setCartItems(java.util.List<CartItem> aCartItems) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<Review> getReviews() {
		throw new UnsupportedOperationException();
	}

	public void setReviews(java.util.List<Review> aReviews) {
		throw new UnsupportedOperationException();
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

	public void setDescription(String aDescription) {
		this._description = aDescription;
	}

	public String getDescription() {
		return this._description;
	}

	public void setPrice(BigDecimal aPrice) {
		this._price = aPrice;
	}

	public BigDecimal getPrice() {
		return this._price;
	}

	public void setImageUrl(String aImageUrl) {
		this._imageUrl = aImageUrl;
	}

	public String getImageUrl() {
		return this._imageUrl;
	}

	public void setCategoryId(Integer aCategoryId) {
		this._categoryId = aCategoryId;
	}

	public Integer getCategoryId() {
		return this._categoryId;
	}

	public void setCuisine(String aCuisine) {
		this._cuisine = aCuisine;
	}

	public String getCuisine() {
		return this._cuisine;
	}

	public void setIsAvailable(Boolean aIsAvailable) {
		this._isAvailable = aIsAvailable;
	}

	public Boolean getIsAvailable() {
		return this._isAvailable;
	}

	public void setStockQuantity(Integer aStockQuantity) {
		this._stockQuantity = aStockQuantity;
	}

	public Integer getStockQuantity() {
		return this._stockQuantity;
	}

	public void setCreatedAt(Date aCreatedAt) {
		this._createdAt = aCreatedAt;
	}

	public Date getCreatedAt() {
		return this._createdAt;
	}

	public void setCategory(MenuCategory aCategory) {
		this._category = aCategory;
	}

	public MenuCategory getCategory() {
		return this._category;
	}

	public void setInventory(Inventory aInventory) {
		this._inventory = aInventory;
	}

	public Inventory getInventory() {
		return this._inventory;
	}
}