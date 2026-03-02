package com.foodordering;

class EmailService {
	private Config _config;

	public EmailService() {
		throw new UnsupportedOperationException();
	}

	public void sendEmail(String aTo, String aSubject, String aBody) {
		throw new UnsupportedOperationException();
	}

	public void sendOrderConfirmationEmail(int aOrderId, String aCustomerEmail) {
		throw new UnsupportedOperationException();
	}

	public void sendOrderStatusUpdateEmail(int aOrderId, String aCustomerEmail, String aStatus) {
		throw new UnsupportedOperationException();
	}

	public void setConfig(Config aConfig) {
		this._config = aConfig;
	}

	public Config getConfig() {
		return this._config;
	}
}