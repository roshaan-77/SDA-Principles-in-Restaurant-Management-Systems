package com.foodordering;

import java.util.List;

class NotificationService {
	private DatabaseModule _database;
	private EmailService _emailService;
	/**
	 * DTOs used by this service
	 */
	private NotificationResponse _notificationResponseDto;

	public NotificationService() {
		throw new UnsupportedOperationException();
	}

	public NotificationResponse createNotification(int aCustomerId, String aType, String aTitle, String aMessage) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<NotificationResponse> getNotificationsByCustomer(int aCustomerId) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<NotificationResponse> getUnreadNotifications(int aCustomerId) {
		throw new UnsupportedOperationException();
	}

	public void markNotificationAsRead(int aNotificationId) {
		throw new UnsupportedOperationException();
	}

	public void sendOrderConfirmation(int aOrderId) {
		throw new UnsupportedOperationException();
	}

	public void sendOrderStatusUpdate(int aOrderId, String aStatus) {
		throw new UnsupportedOperationException();
	}

	public void setDatabase(DatabaseModule aDatabase) {
		this._database = aDatabase;
	}

	public DatabaseModule getDatabase() {
		return this._database;
	}

	public void setEmailService(EmailService aEmailService) {
		this._emailService = aEmailService;
	}

	public EmailService getEmailService() {
		return this._emailService;
	}

	public void setNotificationResponseDto(NotificationResponse aNotificationResponseDto) {
		this._notificationResponseDto = aNotificationResponseDto;
	}

	public NotificationResponse getNotificationResponseDto() {
		return this._notificationResponseDto;
	}
}