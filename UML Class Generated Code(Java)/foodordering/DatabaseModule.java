package com.foodordering;

class DatabaseModule {
	private Config _config;

	public DatabaseModule() {
		throw new UnsupportedOperationException();
	}

	public void initDbPool(String aDatabaseUrl) {
		throw new UnsupportedOperationException();
	}

	public void closeDbPool() {
		throw new UnsupportedOperationException();
	}

	public Object getDbConnection() {
		throw new UnsupportedOperationException();
	}

	public Object getDbCursor(boolean aCommit) {
		throw new UnsupportedOperationException();
	}

	public void initRedis(String aRedisUrl) {
		throw new UnsupportedOperationException();
	}

	public Object getRedis() {
		throw new UnsupportedOperationException();
	}

	public void setConfig(Config aConfig) {
		this._config = aConfig;
	}

	public Config getConfig() {
		return this._config;
	}
}