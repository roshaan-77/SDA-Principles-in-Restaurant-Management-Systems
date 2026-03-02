package com.foodordering;

import java.util.List;

class InventoryService {
	private DatabaseModule _database;
	private AuthModule _authModule;
	/**
	 * DTOs used by this service
	 */
	private Inventory _inventoryEntity;

	public InventoryService() {
		throw new UnsupportedOperationException();
	}

	public Inventory getInventoryByItemId(int aItemId) {
		throw new UnsupportedOperationException();
	}

	public Inventory updateInventory(int aItemId, int aQuantity) {
		throw new UnsupportedOperationException();
	}

	public void reserveInventory(int aItemId, int aQuantity) {
		throw new UnsupportedOperationException();
	}

	public void releaseInventory(int aItemId, int aQuantity) {
		throw new UnsupportedOperationException();
	}

	public void markItemUnavailable(int aItemId) {
		throw new UnsupportedOperationException();
	}

	public void markItemAvailable(int aItemId) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<MenuItem> getLowStockItems(int aThreshold) {
		throw new UnsupportedOperationException();
	}

	public void setDatabase(DatabaseModule aDatabase) {
		this._database = aDatabase;
	}

	public DatabaseModule getDatabase() {
		return this._database;
	}

	public void setAuthModule(AuthModule aAuthModule) {
		this._authModule = aAuthModule;
	}

	public AuthModule getAuthModule() {
		return this._authModule;
	}

	public void setInventoryEntity(Inventory aInventoryEntity) {
		this._inventoryEntity = aInventoryEntity;
	}

	public Inventory getInventoryEntity() {
		return this._inventoryEntity;
	}
}