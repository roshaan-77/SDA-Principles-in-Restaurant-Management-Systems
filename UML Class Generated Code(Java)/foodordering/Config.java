package com.foodordering;

class Config {
	private String _databaseUrl;
	private String _redisUrl;
	private String _secretKey;
	private String _algorithm;
	private Integer _accessTokenExpireMinutes;
	private String _frontendUrl;
	private String _uploadDir;
	private String _paymentGatewayUrl;
	private String _paymentGatewayApiKey;
	private String _smtpHost;
	private String _smtpPort;
	private String _smtpUsername;
	private String _smtpPassword;

	public Config() {
		throw new UnsupportedOperationException();
	}

	public void setDatabaseUrl(String aDatabaseUrl) {
		this._databaseUrl = aDatabaseUrl;
	}

	public String getDatabaseUrl() {
		return this._databaseUrl;
	}

	public void setRedisUrl(String aRedisUrl) {
		this._redisUrl = aRedisUrl;
	}

	public String getRedisUrl() {
		return this._redisUrl;
	}

	public void setSecretKey(String aSecretKey) {
		this._secretKey = aSecretKey;
	}

	public String getSecretKey() {
		return this._secretKey;
	}

	public void setAlgorithm(String aAlgorithm) {
		this._algorithm = aAlgorithm;
	}

	public String getAlgorithm() {
		return this._algorithm;
	}

	public void setAccessTokenExpireMinutes(Integer aAccessTokenExpireMinutes) {
		this._accessTokenExpireMinutes = aAccessTokenExpireMinutes;
	}

	public Integer getAccessTokenExpireMinutes() {
		return this._accessTokenExpireMinutes;
	}

	public void setFrontendUrl(String aFrontendUrl) {
		this._frontendUrl = aFrontendUrl;
	}

	public String getFrontendUrl() {
		return this._frontendUrl;
	}

	public void setUploadDir(String aUploadDir) {
		this._uploadDir = aUploadDir;
	}

	public String getUploadDir() {
		return this._uploadDir;
	}

	public void setPaymentGatewayUrl(String aPaymentGatewayUrl) {
		this._paymentGatewayUrl = aPaymentGatewayUrl;
	}

	public String getPaymentGatewayUrl() {
		return this._paymentGatewayUrl;
	}

	public void setPaymentGatewayApiKey(String aPaymentGatewayApiKey) {
		this._paymentGatewayApiKey = aPaymentGatewayApiKey;
	}

	public String getPaymentGatewayApiKey() {
		return this._paymentGatewayApiKey;
	}

	public void setSmtpHost(String aSmtpHost) {
		this._smtpHost = aSmtpHost;
	}

	public String getSmtpHost() {
		return this._smtpHost;
	}

	public void setSmtpPort(String aSmtpPort) {
		this._smtpPort = aSmtpPort;
	}

	public String getSmtpPort() {
		return this._smtpPort;
	}

	public void setSmtpUsername(String aSmtpUsername) {
		this._smtpUsername = aSmtpUsername;
	}

	public String getSmtpUsername() {
		return this._smtpUsername;
	}

	public void setSmtpPassword(String aSmtpPassword) {
		this._smtpPassword = aSmtpPassword;
	}

	public String getSmtpPassword() {
		return this._smtpPassword;
	}
}