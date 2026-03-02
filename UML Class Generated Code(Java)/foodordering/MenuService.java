package com.foodordering;

import java.util.List;
import java.math.BigDecimal;

class MenuService {
	private DatabaseModule _database;
	private AuthModule _authModule;
	/**
	 * DTOs used by this service
	 */
	private MenuCategoryCreate _menuCategoryCreateDto;
	private MenuCategoryResponse _menuCategoryResponseDto;
	private MenuItemCreate _menuItemCreateDto;
	public MenuItemResponse _menuItemResponseDto;

	public MenuService() {
		throw new UnsupportedOperationException();
	}

	public java.util.List<MenuCategoryResponse> getAllCategories() {
		throw new UnsupportedOperationException();
	}

	public MenuCategoryResponse createCategory(MenuCategoryCreate aCategory) {
		throw new UnsupportedOperationException();
	}

	public MenuCategoryResponse updateCategory(int aCategoryId, MenuCategoryCreate aCategory) {
		throw new UnsupportedOperationException();
	}

	public void deleteCategory(int aCategoryId) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<MenuItemResponse> getAllMenuItems() {
		throw new UnsupportedOperationException();
	}

	public java.util.List<MenuItemResponse> getMenuItemsByCategory(int aCategoryId) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<MenuItemResponse> searchMenuItems(String aSearchTerm, String aCuisine, BigDecimal aMinPrice, BigDecimal aMaxPrice, Double aMinRating) {
		throw new UnsupportedOperationException();
	}

	public MenuItemResponse createMenuItem(MenuItemCreate aItem) {
		throw new UnsupportedOperationException();
	}

	public MenuItemResponse updateMenuItem(int aItemId, MenuItemCreate aItem) {
		throw new UnsupportedOperationException();
	}

	public void deleteMenuItem(int aItemId) {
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

	public void setMenuCategoryCreateDto(MenuCategoryCreate aMenuCategoryCreateDto) {
		this._menuCategoryCreateDto = aMenuCategoryCreateDto;
	}

	public MenuCategoryCreate getMenuCategoryCreateDto() {
		return this._menuCategoryCreateDto;
	}

	public void setMenuCategoryResponseDto(MenuCategoryResponse aMenuCategoryResponseDto) {
		this._menuCategoryResponseDto = aMenuCategoryResponseDto;
	}

	public MenuCategoryResponse getMenuCategoryResponseDto() {
		return this._menuCategoryResponseDto;
	}

	public void setMenuItemCreateDto(MenuItemCreate aMenuItemCreateDto) {
		this._menuItemCreateDto = aMenuItemCreateDto;
	}

	public MenuItemCreate getMenuItemCreateDto() {
		return this._menuItemCreateDto;
	}

	public void setMenuItemResponseDto(MenuItemResponse aMenuItemResponseDto) {
		this._menuItemResponseDto = aMenuItemResponseDto;
	}

	public MenuItemResponse getMenuItemResponseDto() {
		return this._menuItemResponseDto;
	}
}