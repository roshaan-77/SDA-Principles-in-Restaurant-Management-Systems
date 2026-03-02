package com.foodordering;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

class OrderResponse {
	private Integer _orderId;
	private Integer _customerId;
	private String _customerName;
	private String _orderStatus;
	private String _deliveryAddress;
	private String _orderType;
	private BigDecimal _subtotal;
	private BigDecimal _discountAmount;
	private BigDecimal _totalAmount;
	private Date _orderDate;
	private Date _deliveryDate;
	private java.util.Vector<OrderItemResponse> _orderItems;
	/**
	 * Relationships to entities
	 */
	private OrderHeader _orderEntity;
	private Customer _customer;
	private Payment _payment;

	public OrderResponse() {
		throw new UnsupportedOperationException();
	}

	public java.util.List<OrderItemResponse> getOrderItems() {
		throw new UnsupportedOperationException();
	}

	public void setOrderItems(java.util.List<OrderItemResponse> aOrderItems) {
		throw new UnsupportedOperationException();
	}

	public void setOrderId(Integer aOrderId) {
		this._orderId = aOrderId;
	}

	public Integer getOrderId() {
		return this._orderId;
	}

	public void setCustomerId(Integer aCustomerId) {
		this._customerId = aCustomerId;
	}

	public Integer getCustomerId() {
		return this._customerId;
	}

	public void setCustomerName(String aCustomerName) {
		this._customerName = aCustomerName;
	}

	public String getCustomerName() {
		return this._customerName;
	}

	public void setOrderStatus(String aOrderStatus) {
		this._orderStatus = aOrderStatus;
	}

	public String getOrderStatus() {
		return this._orderStatus;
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

	public void setSubtotal(BigDecimal aSubtotal) {
		this._subtotal = aSubtotal;
	}

	public BigDecimal getSubtotal() {
		return this._subtotal;
	}

	public void setDiscountAmount(BigDecimal aDiscountAmount) {
		this._discountAmount = aDiscountAmount;
	}

	public BigDecimal getDiscountAmount() {
		return this._discountAmount;
	}

	public void setTotalAmount(BigDecimal aTotalAmount) {
		this._totalAmount = aTotalAmount;
	}

	public BigDecimal getTotalAmount() {
		return this._totalAmount;
	}

	public void setOrderDate(Date aOrderDate) {
		this._orderDate = aOrderDate;
	}

	public Date getOrderDate() {
		return this._orderDate;
	}

	public void setDeliveryDate(Date aDeliveryDate) {
		this._deliveryDate = aDeliveryDate;
	}

	public Date getDeliveryDate() {
		return this._deliveryDate;
	}

	public void setOrderEntity(OrderHeader aOrderEntity) {
		this._orderEntity = aOrderEntity;
	}

	public OrderHeader getOrderEntity() {
		return this._orderEntity;
	}

	public void setCustomer(Customer aCustomer) {
		this._customer = aCustomer;
	}

	public Customer getCustomer() {
		return this._customer;
	}

	public void setPayment(Payment aPayment) {
		this._payment = aPayment;
	}

	public Payment getPayment() {
		return this._payment;
	}
}