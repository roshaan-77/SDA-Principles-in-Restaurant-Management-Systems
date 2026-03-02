package com.foodordering;

import java.util.Date;

class DashboardService {
	private DatabaseModule _database;
	private AuthModule _authModule;
	/**
	 * DTOs used by this service
	 */
	private DashboardResponse _dashboardResponseDto;

	public DashboardService() {
		throw new UnsupportedOperationException();
	}

	public DashboardResponse getDashboardData() {
		throw new UnsupportedOperationException();
	}

	public DashboardResponse getDashboardDataByDateRange(Date aStartDate, Date aEndDate) {
		throw new UnsupportedOperationException();
	}

	public void setDatabase(DatabaseModule aDatabase) {
		this._database = aDatabase;
	}

	public DatabaseModule getDatabase() {
		return this._database;
	}

	public void setAuthModule(AuthModule aAuthModule) {
		this._authModule = aAuthModule;
	}

	public AuthModule getAuthModule() {
		return this._authModule;
	}

	public void setDashboardResponseDto(DashboardResponse aDashboardResponseDto) {
		this._dashboardResponseDto = aDashboardResponseDto;
	}

	public DashboardResponse getDashboardResponseDto() {
		return this._dashboardResponseDto;
	}
}