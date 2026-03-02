package com.foodordering;

import java.math.BigDecimal;
import java.util.Date;

class Payment {
	private Integer _paymentId;
	private Integer _orderId;
	private String _paymentMethod;
	private String _paymentStatus;
	private BigDecimal _amount;
	private String _transactionId;
	private Date _paymentDate;
	private Date _createdAt;
	/**
	 * Relationships
	 */
	private OrderHeader _order;

	public Payment() {
		throw new UnsupportedOperationException();
	}

	public void setPaymentId(Integer aPaymentId) {
		this._paymentId = aPaymentId;
	}

	public Integer getPaymentId() {
		return this._paymentId;
	}

	public void setOrderId(Integer aOrderId) {
		this._orderId = aOrderId;
	}

	public Integer getOrderId() {
		return this._orderId;
	}

	public void setPaymentMethod(String aPaymentMethod) {
		this._paymentMethod = aPaymentMethod;
	}

	public String getPaymentMethod() {
		return this._paymentMethod;
	}

	public void setPaymentStatus(String aPaymentStatus) {
		this._paymentStatus = aPaymentStatus;
	}

	public String getPaymentStatus() {
		return this._paymentStatus;
	}

	public void setAmount(BigDecimal aAmount) {
		this._amount = aAmount;
	}

	public BigDecimal getAmount() {
		return this._amount;
	}

	public void setTransactionId(String aTransactionId) {
		this._transactionId = aTransactionId;
	}

	public String getTransactionId() {
		return this._transactionId;
	}

	public void setPaymentDate(Date aPaymentDate) {
		this._paymentDate = aPaymentDate;
	}

	public Date getPaymentDate() {
		return this._paymentDate;
	}

	public void setCreatedAt(Date aCreatedAt) {
		this._createdAt = aCreatedAt;
	}

	public Date getCreatedAt() {
		return this._createdAt;
	}

	public void setOrder(OrderHeader aOrder) {
		this._order = aOrder;
	}

	public OrderHeader getOrder() {
		return this._order;
	}
}