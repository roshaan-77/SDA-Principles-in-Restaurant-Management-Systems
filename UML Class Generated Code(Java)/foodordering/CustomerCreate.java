package com.foodordering;

/**
 * ===========================
 * DTOs (Data Transfer Objects)
 * ===========================
 */
class CustomerCreate {
	private String _name;
	private String _email;
	private String _password;
	private String _phone;
	private String _address;

	public CustomerCreate() {
		throw new UnsupportedOperationException();
	}

	public CustomerCreate(String aName, String aEmail, String aPassword, String aPhone, String aAddress) {
		throw new UnsupportedOperationException();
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

	public void setPassword(String aPassword) {
		this._password = aPassword;
	}

	public String getPassword() {
		return this._password;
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
}