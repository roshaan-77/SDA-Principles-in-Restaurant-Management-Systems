package com.foodordering;

import java.util.Date;

class Inventory {
	private Integer _inventoryId;
	private Integer _itemId;
	private Integer _stockQuantity;
	private Integer _reservedQuantity;
	private Integer _availableQuantity;
	private Date _lastUpdated;
	/**
	 * Relationships
	 */
	private MenuItem _menuItem;

	public Inventory() {
		throw new UnsupportedOperationException();
	}

	public void setInventoryId(Integer aInventoryId) {
		this._inventoryId = aInventoryId;
	}

	public Integer getInventoryId() {
		return this._inventoryId;
	}

	public void setItemId(Integer aItemId) {
		this._itemId = aItemId;
	}

	public Integer getItemId() {
		return this._itemId;
	}

	public void setStockQuantity(Integer aStockQuantity) {
		this._stockQuantity = aStockQuantity;
	}

	public Integer getStockQuantity() {
		return this._stockQuantity;
	}

	public void setReservedQuantity(Integer aReservedQuantity) {
		this._reservedQuantity = aReservedQuantity;
	}

	public Integer getReservedQuantity() {
		return this._reservedQuantity;
	}

	public void setAvailableQuantity(Integer aAvailableQuantity) {
		this._availableQuantity = aAvailableQuantity;
	}

	public Integer getAvailableQuantity() {
		return this._availableQuantity;
	}

	public void setLastUpdated(Date aLastUpdated) {
		this._lastUpdated = aLastUpdated;
	}

	public Date getLastUpdated() {
		return this._lastUpdated;
	}

	public void setMenuItem(MenuItem aMenuItem) {
		this._menuItem = aMenuItem;
	}

	public MenuItem getMenuItem() {
		return this._menuItem;
	}
}