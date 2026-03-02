package com.foodordering;

import java.util.Date;
import java.util.List;

class MenuCategory {
	private Integer _categoryId;
	private String _categoryName;
	private String _description;
	private String _imageUrl;
	private Date _createdAt;
	/**
	 * Relationships
	 */
	private java.util.Vector<MenuItem> _menuItems;

	public MenuCategory() {
		throw new UnsupportedOperationException();
	}

	public java.util.List<MenuItem> getMenuItems() {
		throw new UnsupportedOperationException();
	}

	public void setMenuItems(java.util.List<MenuItem> aMenuItems) {
		throw new UnsupportedOperationException();
	}

	public void setCategoryId(Integer aCategoryId) {
		this._categoryId = aCategoryId;
	}

	public Integer getCategoryId() {
		return this._categoryId;
	}

	public void setCategoryName(String aCategoryName) {
		this._categoryName = aCategoryName;
	}

	public String getCategoryName() {
		return this._categoryName;
	}

	public void setDescription(String aDescription) {
		this._description = aDescription;
	}

	public String getDescription() {
		return this._description;
	}

	public void setImageUrl(String aImageUrl) {
		this._imageUrl = aImageUrl;
	}

	public String getImageUrl() {
		return this._imageUrl;
	}

	public void setCreatedAt(Date aCreatedAt) {
		this._createdAt = aCreatedAt;
	}

	public Date getCreatedAt() {
		return this._createdAt;
	}
}