package com.foodordering;

import java.util.Date;

class CustomerResponse {
	private Integer _customerId;
	private String _name;
	private String _email;
	private String _phone;
	private String _address;
	private Date _createdAt;
	/**
	 * Relationship to entity
	 */
	private Customer _customer;

	public CustomerResponse() {
		throw new UnsupportedOperationException();
	}

	public void setCustomerId(Integer aCustomerId) {
		this._customerId = aCustomerId;
	}

	public Integer getCustomerId() {
		return this._customerId;
	}

	public void setName(String aName) {
		this._name = aName;
	}

	public String getName() {
		return this._name;
	}

	public void setEmail(String aEmail) {
		this._email = aEmail;
	}

	public String getEmail() {
		return this._email;
	}

	public void setPhone(String aPhone) {
		this._phone = aPhone;
	}

	public String getPhone() {
		return this._phone;
	}

	public void setAddress(String aAddress) {
		this._address = aAddress;
	}

	public String getAddress() {
		return this._address;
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
}