package com.foodordering;

import java.math.BigDecimal;

class PaymentCreate {
	private Integer _orderId;
	private String _paymentMethod;
	private BigDecimal _amount;
	private String _transactionId;

	public PaymentCreate() {
		throw new UnsupportedOperationException();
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
}