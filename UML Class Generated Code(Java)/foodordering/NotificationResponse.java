package com.foodordering;

import java.util.Date;

class NotificationResponse {
	private Integer _notificationId;
	private Integer _customerId;
	private String _notificationType;
	private String _title;
	private String _message;
	private Boolean _isRead;
	private Date _createdAt;
	/**
	 * Relationships to entities
	 */
	private Notification _notificationEntity;
	private Customer _customer;

	public NotificationResponse() {
		throw new UnsupportedOperationException();
	}

	public void setNotificationId(Integer aNotificationId) {
		this._notificationId = aNotificationId;
	}

	public Integer getNotificationId() {
		return this._notificationId;
	}

	public void setCustomerId(Integer aCustomerId) {
		this._customerId = aCustomerId;
	}

	public Integer getCustomerId() {
		return this._customerId;
	}

	public void setNotificationType(String aNotificationType) {
		this._notificationType = aNotificationType;
	}

	public String getNotificationType() {
		return this._notificationType;
	}

	public void setTitle(String aTitle) {
		this._title = aTitle;
	}

	public String getTitle() {
		return this._title;
	}

	public void setMessage(String aMessage) {
		this._message = aMessage;
	}

	public String getMessage() {
		return this._message;
	}

	public void setIsRead(Boolean aIsRead) {
		this._isRead = aIsRead;
	}

	public Boolean getIsRead() {
		return this._isRead;
	}

	public void setCreatedAt(Date aCreatedAt) {
		this._createdAt = aCreatedAt;
	}

	public Date getCreatedAt() {
		return this._createdAt;
	}

	public void setNotificationEntity(Notification aNotificationEntity) {
		this._notificationEntity = aNotificationEntity;
	}

	public Notification getNotificationEntity() {
		return this._notificationEntity;
	}

	public void setCustomer(Customer aCustomer) {
		this._customer = aCustomer;
	}

	public Customer getCustomer() {
		return this._customer;
	}
}