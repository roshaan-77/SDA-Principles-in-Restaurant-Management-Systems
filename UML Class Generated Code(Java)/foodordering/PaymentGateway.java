package com.foodordering;

import java.util.Map;
import java.math.BigDecimal;

class PaymentGateway {
	private Config _config;

	public PaymentGateway() {
		throw new UnsupportedOperationException();
	}

	public java.util.Map<String, String> processPayment(String aPaymentMethod, BigDecimal aAmount, String aTransactionId) {
		throw new UnsupportedOperationException();
	}

	public java.util.Map<String, String> processRefund(String aTransactionId, BigDecimal aAmount) {
		throw new UnsupportedOperationException();
	}

	public void setConfig(Config aConfig) {
		this._config = aConfig;
	}

	public Config getConfig() {
		return this._config;
	}
}