package com.foodordering;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

class OrderHeader {
	private Integer _orderId;
	private Integer _customerId;
	private String _orderStatus;
	private String _deliveryAddress;
	private String _orderType;
	private BigDecimal _subtotal;
	private BigDecimal _discountAmount;
	private BigDecimal _totalAmount;
	private Integer _offerId;
	private Date _orderDate;
	private Date _deliveryDate;
	private Date _createdAt;
	/**
	 * Relationships
	 */
	private Customer _customer;
	private Offer _offer;
	private java.util.Vector<OrderItem> _orderItems;
	private Payment _payment;

	public OrderHeader() {
		throw new UnsupportedOperationException();
	}

	public java.util.List<OrderItem> getOrderItems() {
		throw new UnsupportedOperationException();
	}

	public void setOrderItems(java.util.List<OrderItem> aOrderItems) {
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

	public void setOfferId(Integer aOfferId) {
		this._offerId = aOfferId;
	}

	public Integer getOfferId() {
		return this._offerId;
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

	public void setCreatedAt(Date aCreatedAt) {
		this._createdAt = aCreatedAt;
	}

	public Date getCreatedAt() {
		return this._createdAt;
	}

	public void setCustomer(Customer aCustomer) {
		this._customer = aCustomer;
	}

	public Customer getCustomer() {
		return this._customer;
	}

	public void setOffer(Offer aOffer) {
		this._offer = aOffer;
	}

	public Offer getOffer() {
		return this._offer;
	}

	public void setPayment(Payment aPayment) {
		this._payment = aPayment;
	}

	public Payment getPayment() {
		return this._payment;
	}
}