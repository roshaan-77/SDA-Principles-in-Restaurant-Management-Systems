package com.foodordering;

import java.util.Date;
import java.util.List;
import java.util.Map;

class ReportingService {
	private DatabaseModule _database;
	private AuthModule _authModule;
	/**
	 * DTOs used by this service
	 */
	private SalesReportResponse _salesReportResponseDto;

	public ReportingService() {
		throw new UnsupportedOperationException();
	}

	public SalesReportResponse generateDailyReport(Date aDate) {
		throw new UnsupportedOperationException();
	}

	public SalesReportResponse generateWeeklyReport(Date aStartDate, Date aEndDate) {
		throw new UnsupportedOperationException();
	}

	public SalesReportResponse generateMonthlyReport(int aYear, int aMonth) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<java.util.Map<String, Object>> getTopSellingItems(Date aStartDate, Date aEndDate, int aLimit) {
		throw new UnsupportedOperationException();
	}

	public java.util.List<java.util.Map<String, Object>> getCategorySales(Date aStartDate, Date aEndDate) {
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

	public void setSalesReportResponseDto(SalesReportResponse aSalesReportResponseDto) {
		this._salesReportResponseDto = aSalesReportResponseDto;
	}

	public SalesReportResponse getSalesReportResponseDto() {
		return this._salesReportResponseDto;
	}
}