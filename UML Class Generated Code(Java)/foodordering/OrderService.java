package com.foodordering;

import java.util.List;

class OrderService {
	private DatabaseModule _database;
	private AuthModule _authModule;
	private NotificationService _notificationService;
	private InventoryService _inventoryService;
	/**
	 * DTOs used by this service
	 */
	private OrderCreate _orderCreateDto;
	private OrderResponse _orderResponseDto;
	private OrderItemResponse _orderItemResponseDto;

	public OrderService() {
		throw new UnsupportedOperationException();
	}

	public OrderResponse createOrder(OrderCreate aOrder) {
		throw new UnsupportedOperationException();
	}

	public OrderResponse getOrderById(int aOrderId) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<OrderResponse> getOrdersByCustomer(int aCustomerId) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<OrderResponse> getAllOrders() {
		throw new UnsupportedOperationException();
	}

	public OrderResponse updateOrderStatus(int aOrderId, String aStatus) {
		throw new UnsupportedOperationException();
	}

	public OrderResponse cancelOrder(int aOrderId, int aCustomerId) {
		throw new UnsupportedOperationException();
	}

	public void processRefund(int aOrderId, int aCustomerId) {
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

	public void setNotificationService(NotificationService aNotificationService) {
		this._notificationService = aNotificationService;
	}

	public NotificationService getNotificationService() {
		return this._notificationService;
	}

	public void setInventoryService(InventoryService aInventoryService) {
		this._inventoryService = aInventoryService;
	}

	public InventoryService getInventoryService() {
		return this._inventoryService;
	}

	public void setOrderCreateDto(OrderCreate aOrderCreateDto) {
		this._orderCreateDto = aOrderCreateDto;
	}

	public OrderCreate getOrderCreateDto() {
		return this._orderCreateDto;
	}

	public void setOrderResponseDto(OrderResponse aOrderResponseDto) {
		this._orderResponseDto = aOrderResponseDto;
	}

	public OrderResponse getOrderResponseDto() {
		return this._orderResponseDto;
	}

	public void setOrderItemResponseDto(OrderItemResponse aOrderItemResponseDto) {
		this._orderItemResponseDto = aOrderItemResponseDto;
	}

	public OrderItemResponse getOrderItemResponseDto() {
		return this._orderItemResponseDto;
	}
}