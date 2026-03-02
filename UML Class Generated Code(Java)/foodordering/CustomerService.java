package com.foodordering;

import java.util.List;

/**
 * ===========================
 * Backend Services
 * ===========================
 */
class CustomerService {
	private AuthModule _authModule;
	private DatabaseModule _database;
	/**
	 * DTOs used by this service
	 */
	private CustomerCreate _customerCreateDto;
	private CustomerLogin _customerLoginDto;
	private CustomerResponse _customerResponseDto;
	private TokenResponse _tokenResponseDto;

	public CustomerService() {
		throw new UnsupportedOperationException();
	}

	public TokenResponse registerCustomer(CustomerCreate aCustomer) {
		throw new UnsupportedOperationException();
	}

	public TokenResponse login(CustomerLogin aCredentials) {
		throw new UnsupportedOperationException();
	}

	public CustomerResponse getCustomerById(int aCustomerId) {
		throw new UnsupportedOperationException();
	}

	public CustomerResponse updateCustomer(int aCustomerId, CustomerCreate aCustomer) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<CustomerResponse> getAllCustomers() {
		throw new UnsupportedOperationException();
	}

	public void deleteCustomer(int aCustomerId) {
		throw new UnsupportedOperationException();
	}

	public void setAuthModule(AuthModule aAuthModule) {
		this._authModule = aAuthModule;
	}

	public AuthModule getAuthModule() {
		return this._authModule;
	}

	public void setDatabase(DatabaseModule aDatabase) {
		this._database = aDatabase;
	}

	public DatabaseModule getDatabase() {
		return this._database;
	}

	public void setCustomerCreateDto(CustomerCreate aCustomerCreateDto) {
		this._customerCreateDto = aCustomerCreateDto;
	}

	public CustomerCreate getCustomerCreateDto() {
		return this._customerCreateDto;
	}

	public void setCustomerLoginDto(CustomerLogin aCustomerLoginDto) {
		this._customerLoginDto = aCustomerLoginDto;
	}

	public CustomerLogin getCustomerLoginDto() {
		return this._customerLoginDto;
	}

	public void setCustomerResponseDto(CustomerResponse aCustomerResponseDto) {
		this._customerResponseDto = aCustomerResponseDto;
	}

	public CustomerResponse getCustomerResponseDto() {
		return this._customerResponseDto;
	}

	public void setTokenResponseDto(TokenResponse aTokenResponseDto) {
		this._tokenResponseDto = aTokenResponseDto;
	}

	public TokenResponse getTokenResponseDto() {
		return this._tokenResponseDto;
	}
}