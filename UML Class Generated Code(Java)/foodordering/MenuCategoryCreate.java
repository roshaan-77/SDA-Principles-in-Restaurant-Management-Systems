package com.foodordering;

class MenuCategoryCreate {
	private String _categoryName;
	private String _description;
	private String _imageUrl;

	public MenuCategoryCreate() {
		throw new UnsupportedOperationException();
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
}