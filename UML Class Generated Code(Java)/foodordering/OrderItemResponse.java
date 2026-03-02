package com.foodordering;

import java.math.BigDecimal;

class OrderItemResponse {
	private Integer _orderItemId;
	private Integer _orderId;
	private Integer _itemId;
	private String _itemName;
	private Integer _quantity;
	private BigDecimal _priceAtOrder;
	private BigDecimal _subtotal;
	/**
	 * Relationships to entities
	 */
	private OrderItem _orderItemEntity;
	private OrderHeader _order;
	private MenuItem _menuItem;

	public OrderItemResponse() {
		throw new UnsupportedOperationException();
	}

	public void setOrderItemId(Integer aOrderItemId) {
		this._orderItemId = aOrderItemId;
	}

	public Integer getOrderItemId() {
		return this._orderItemId;
	}

	public void setOrderId(Integer aOrderId) {
		this._orderId = aOrderId;
	}

	public Integer getOrderId() {
		return this._orderId;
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

	public void setQuantity(Integer aQuantity) {
		this._quantity = aQuantity;
	}

	public Integer getQuantity() {
		return this._quantity;
	}

	public void setPriceAtOrder(BigDecimal aPriceAtOrder) {
		this._priceAtOrder = aPriceAtOrder;
	}

	public BigDecimal getPriceAtOrder() {
		return this._priceAtOrder;
	}

	public void setSubtotal(BigDecimal aSubtotal) {
		this._subtotal = aSubtotal;
	}

	public BigDecimal getSubtotal() {
		return this._subtotal;
	}

	public void setOrderItemEntity(OrderItem aOrderItemEntity) {
		this._orderItemEntity = aOrderItemEntity;
	}

	public OrderItem getOrderItemEntity() {
		return this._orderItemEntity;
	}

	public void setOrder(OrderHeader aOrder) {
		this._order = aOrder;
	}

	public OrderHeader getOrder() {
		return this._order;
	}

	public void setMenuItem(MenuItem aMenuItem) {
		this._menuItem = aMenuItem;
	}

	public MenuItem getMenuItem() {
		return this._menuItem;
	}
}