package com.foodordering;

class PaymentService {
	private DatabaseModule _database;
	private AuthModule _authModule;
	private PaymentGateway _paymentGateway;
	/**
	 * DTOs used by this service
	 */
	private PaymentCreate _paymentCreateDto;
	private PaymentResponse _paymentResponseDto;

	public PaymentService() {
		throw new UnsupportedOperationException();
	}

	public PaymentResponse processPayment(PaymentCreate aPayment) {
		throw new UnsupportedOperationException();
	}

	public PaymentResponse getPaymentById(int aPaymentId) {
		throw new UnsupportedOperationException();
	}

	public PaymentResponse getPaymentByOrderId(int aOrderId) {
		throw new UnsupportedOperationException();
	}

	public PaymentResponse refundPayment(int aPaymentId) {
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

	public void setPaymentGateway(PaymentGateway aPaymentGateway) {
		this._paymentGateway = aPaymentGateway;
	}

	public PaymentGateway getPaymentGateway() {
		return this._paymentGateway;
	}

	public void setPaymentCreateDto(PaymentCreate aPaymentCreateDto) {
		this._paymentCreateDto = aPaymentCreateDto;
	}

	public PaymentCreate getPaymentCreateDto() {
		return this._paymentCreateDto;
	}

	public void setPaymentResponseDto(PaymentResponse aPaymentResponseDto) {
		this._paymentResponseDto = aPaymentResponseDto;
	}

	public PaymentResponse getPaymentResponseDto() {
		return this._paymentResponseDto;
	}
}