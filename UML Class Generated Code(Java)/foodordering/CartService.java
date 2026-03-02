package com.foodordering;

class CartService {
	private DatabaseModule _database;
	private AuthModule _authModule;
	/**
	 * DTOs used by this service
	 */
	private CartItemCreate _cartItemCreateDto;
	private CartItemResponse _cartItemResponseDto;
	private CartResponse _cartResponseDto;

	public CartService() {
		throw new UnsupportedOperationException();
	}

	public CartResponse getCart(int aCustomerId) {
		throw new UnsupportedOperationException();
	}

	public CartItemResponse addItemToCart(int aCustomerId, CartItemCreate aCartItem) {
		throw new UnsupportedOperationException();
	}

	public CartItemResponse updateCartItem(int aCartItemId, int aQuantity) {
		throw new UnsupportedOperationException();
	}

	public void removeCartItem(int aCartItemId) {
		throw new UnsupportedOperationException();
	}

	public void clearCart(int aCustomerId) {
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

	public void setCartItemCreateDto(CartItemCreate aCartItemCreateDto) {
		this._cartItemCreateDto = aCartItemCreateDto;
	}

	public CartItemCreate getCartItemCreateDto() {
		return this._cartItemCreateDto;
	}

	public void setCartItemResponseDto(CartItemResponse aCartItemResponseDto) {
		this._cartItemResponseDto = aCartItemResponseDto;
	}

	public CartItemResponse getCartItemResponseDto() {
		return this._cartItemResponseDto;
	}

	public void setCartResponseDto(CartResponse aCartResponseDto) {
		this._cartResponseDto = aCartResponseDto;
	}

	public CartResponse getCartResponseDto() {
		return this._cartResponseDto;
	}
}