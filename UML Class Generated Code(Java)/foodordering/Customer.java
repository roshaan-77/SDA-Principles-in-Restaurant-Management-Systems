package com.foodordering;

import java.util.Date;
import java.util.List;

/**
 * ===========================
 * Database Entities
 * ===========================
 */
class Customer {
	private Integer _customerId;
	private String _name;
	private String _email;
	private String _password;
	private String _phone;
	private String _address;
	private Date _createdAt;
	/**
	 * Relationships
	 */
	private java.util.Vector<OrderHeader> _orders;
	private java.util.Vector<Cart> _carts;
	private java.util.Vector<Review> _reviews;
	private java.util.Vector<Notification> _notifications;

	public Customer() {
		throw new UnsupportedOperationException();
	}

	public java.util.List<OrderHeader> getOrders() {
		throw new UnsupportedOperationException();
	}

	public void setOrders(java.util.List<OrderHeader> aOrders) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<Cart> getCarts() {
		throw new UnsupportedOperationException();
	}

	public void setCarts(java.util.List<Cart> aCarts) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<Review> getReviews() {
		throw new UnsupportedOperationException();
	}

	public void setReviews(java.util.List<Review> aReviews) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<Notification> getNotifications() {
		throw new UnsupportedOperationException();
	}

	public void setNotifications(java.util.List<Notification> aNotifications) {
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

	public void setCreatedAt(Date aCreatedAt) {
		this._createdAt = aCreatedAt;
	}

	public Date getCreatedAt() {
		return this._createdAt;
	}
}