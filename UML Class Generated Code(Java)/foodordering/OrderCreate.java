package com.foodordering;

import java.util.List;

class OrderCreate {
	private Integer _customerId;
	private String _deliveryAddress;
	private String _orderType;
	private java.util.Vector<OrderItemCreate> _orderItems;
	private Integer _offerId;

	public OrderCreate() {
		throw new UnsupportedOperationException();
	}

	public java.util.List<OrderItemCreate> getOrderItems() {
		throw new UnsupportedOperationException();
	}

	public void setOrderItems(java.util.List<OrderItemCreate> aOrderItems) {
		throw new UnsupportedOperationException();
	}

	public void setCustomerId(Integer aCustomerId) {
		this._customerId = aCustomerId;
	}

	public Integer getCustomerId() {
		return this._customerId;
	}

	public void setDeliveryAddress(String aDeliveryAddress) {
		this._deliveryAddress = aDeliveryAddress;
	}

	public String getDeliveryAddress() {
		return this._deliveryAddress;
	}

	public void setOrderType(String aOrderType) {
		this._orderType = aOrderType;
	}

	public String getOrderType() {
		return this._orderType;
	}

	public void setOfferId(Integer aOfferId) {
		this._offerId = aOfferId;
	}

	public Integer getOfferId() {
		return this._offerId;
	}
}