package com.foodordering;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

class DashboardResponse {
	private Integer _totalOrders;
	private Integer _activeOrders;
	private BigDecimal _dailyRevenue;
	private BigDecimal _weeklyRevenue;
	private BigDecimal _monthlyRevenue;
	private java.util.List<java.util.Map<String, Object>> _topSellingItems;
	private java.util.List<java.util.Map<String, Object>> _recentOrders;

	public DashboardResponse() {
		throw new UnsupportedOperationException();
	}

	public void setTotalOrders(Integer aTotalOrders) {
		this._totalOrders = aTotalOrders;
	}

	public Integer getTotalOrders() {
		return this._totalOrders;
	}

	public void setActiveOrders(Integer aActiveOrders) {
		this._activeOrders = aActiveOrders;
	}

	public Integer getActiveOrders() {
		return this._activeOrders;
	}

	public void setDailyRevenue(BigDecimal aDailyRevenue) {
		this._dailyRevenue = aDailyRevenue;
	}

	public BigDecimal getDailyRevenue() {
		return this._dailyRevenue;
	}

	public void setWeeklyRevenue(BigDecimal aWeeklyRevenue) {
		this._weeklyRevenue = aWeeklyRevenue;
	}

	public BigDecimal getWeeklyRevenue() {
		return this._weeklyRevenue;
	}

	public void setMonthlyRevenue(BigDecimal aMonthlyRevenue) {
		this._monthlyRevenue = aMonthlyRevenue;
	}

	public BigDecimal getMonthlyRevenue() {
		return this._monthlyRevenue;
	}

	public void setTopSellingItems(java.util.List<java.util.Map<String, Object>> aTopSellingItems) {
		this._topSellingItems = aTopSellingItems;
	}

	public java.util.List<java.util.Map<String, Object>> getTopSellingItems() {
		return this._topSellingItems;
	}

	public void setRecentOrders(java.util.List<java.util.Map<String, Object>> aRecentOrders) {
		this._recentOrders = aRecentOrders;
	}

	public java.util.List<java.util.Map<String, Object>> getRecentOrders() {
		return this._recentOrders;
	}
}