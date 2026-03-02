package com.foodordering;

import java.util.Map;

class TokenResponse {
	private String _accessToken;
	private String _tokenType;
	private java.util.Map<String, Object> _user;

	public TokenResponse() {
		throw new UnsupportedOperationException();
	}

	public void setAccessToken(String aAccessToken) {
		this._accessToken = aAccessToken;
	}

	public String getAccessToken() {
		return this._accessToken;
	}

	public void setTokenType(String aTokenType) {
		this._tokenType = aTokenType;
	}

	public String getTokenType() {
		return this._tokenType;
	}

	public void setUser(java.util.Map<String, Object> aUser) {
		this._user = aUser;
	}

	public java.util.Map<String, Object> getUser() {
		return this._user;
	}
}