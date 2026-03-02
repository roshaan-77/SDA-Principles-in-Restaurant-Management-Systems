package com.foodordering;

import java.util.Map;

class JwtService {
	private Config _config;

	public JwtService() {
		throw new UnsupportedOperationException();
	}

	public String createAccessToken(java.util.Map<String, String> aData, int aExpireMinutes) {
		throw new UnsupportedOperationException();
	}

	public java.util.Map<String, String> decodeToken(String aToken) {
		throw new UnsupportedOperationException();
	}

	public void setConfig(Config aConfig) {
		this._config = aConfig;
	}

	public Config getConfig() {
		return this._config;
	}
}