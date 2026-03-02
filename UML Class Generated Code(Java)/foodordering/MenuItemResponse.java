package com.foodordering;

import java.math.BigDecimal;

class MenuItemResponse {
	private Integer _itemId;
	private String _itemName;
	private String _description;
	private BigDecimal _price;
	private String _imageUrl;
	private String _cuisine;
	private Boolean _isAvailable;
	private Double _averageRating;
	private Integer _stockQuantity;
	private String _categoryName;
	/**
	 * Relationships to entities
	 */
	private MenuItem _itemEntity;
	private MenuCategory _category;

	public MenuItemResponse() {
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

	public void setAverageRating(Double aAverageRating) {
		this._averageRating = aAverageRating;
	}

	public Double getAverageRating() {
		return this._averageRating;
	}

	public void setStockQuantity(Integer aStockQuantity) {
		this._stockQuantity = aStockQuantity;
	}

	public Integer getStockQuantity() {
		return this._stockQuantity;
	}

	public void setCategoryName(String aCategoryName) {
		this._categoryName = aCategoryName;
	}

	public String getCategoryName() {
		return this._categoryName;
	}

	public void setItemEntity(MenuItem aItemEntity) {
		this._itemEntity = aItemEntity;
	}

	public MenuItem getItemEntity() {
		return this._itemEntity;
	}

	public void setCategory(MenuCategory aCategory) {
		this._category = aCategory;
	}

	public MenuCategory getCategory() {
		return this._category;
	}
}