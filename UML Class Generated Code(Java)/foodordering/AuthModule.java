package com.foodordering;

import java.util.Map;
import java.util.List;

/**
 * Infrastructure classes (simplified for diagram)
 */
class AuthModule {
	private JwtService _jwtService;
	private PasswordService _passwordService;
	private DatabaseModule _database;

	public AuthModule() {
		throw new UnsupportedOperationException();
	}

	public java.util.Map<String, String> getCurrentUser(String aToken) {
		throw new UnsupportedOperationException();
	}

	public boolean requireRole(java.util.Map<String, String> aUser, java.util.List<String> aRoles) {
		throw new UnsupportedOperationException();
	}

	public void setJwtService(JwtService aJwtService) {
		this._jwtService = aJwtService;
	}

	public JwtService getJwtService() {
		return this._jwtService;
	}

	public void setPasswordService(PasswordService aPasswordService) {
		this._passwordService = aPasswordService;
	}

	public PasswordService getPasswordService() {
		return this._passwordService;
	}

	public void setDatabase(DatabaseModule aDatabase) {
		this._database = aDatabase;
	}

	public DatabaseModule getDatabase() {
		return this._database;
	}
}