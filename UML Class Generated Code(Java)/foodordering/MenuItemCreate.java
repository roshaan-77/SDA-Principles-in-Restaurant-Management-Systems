package com.foodordering;

import java.math.BigDecimal;

class MenuItemCreate {
	private String _itemName;
	private String _description;
	private BigDecimal _price;
	private String _imageUrl;
	private Integer _categoryId;
	private String _cuisine;
	private Integer _stockQuantity;

	public MenuItemCreate() {
		throw new UnsupportedOperationException();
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

	public void setStockQuantity(Integer aStockQuantity) {
		this._stockQuantity = aStockQuantity;
	}

	public Integer getStockQuantity() {
		return this._stockQuantity;
	}
}