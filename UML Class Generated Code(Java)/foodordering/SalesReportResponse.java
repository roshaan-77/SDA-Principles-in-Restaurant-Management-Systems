package com.foodordering;

import java.util.Date;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

class SalesReportResponse {
	private Date _reportDate;
	private String _reportType;
	private BigDecimal _totalSales;
	private Integer _totalOrders;
	private BigDecimal _averageOrderValue;
	private java.util.List<java.util.Map<String, Object>> _itemSales;
	private java.util.List<java.util.Map<String, Object>> _categorySales;

	public SalesReportResponse() {
		throw new UnsupportedOperationException();
	}

	public void setReportDate(Date aReportDate) {
		this._reportDate = aReportDate;
	}

	public Date getReportDate() {
		return this._reportDate;
	}

	public void setReportType(String aReportType) {
		this._reportType = aReportType;
	}

	public String getReportType() {
		return this._reportType;
	}

	public void setTotalSales(BigDecimal aTotalSales) {
		this._totalSales = aTotalSales;
	}

	public BigDecimal getTotalSales() {
		return this._totalSales;
	}

	public void setTotalOrders(Integer aTotalOrders) {
		this._totalOrders = aTotalOrders;
	}

	public Integer getTotalOrders() {
		return this._totalOrders;
	}

	public void setAverageOrderValue(BigDecimal aAverageOrderValue) {
		this._averageOrderValue = aAverageOrderValue;
	}

	public BigDecimal getAverageOrderValue() {
		return this._averageOrderValue;
	}

	public void setItemSales(java.util.List<java.util.Map<String, Object>> aItemSales) {
		this._itemSales = aItemSales;
	}

	public java.util.List<java.util.Map<String, Object>> getItemSales() {
		return this._itemSales;
	}

	public void setCategorySales(java.util.List<java.util.Map<String, Object>> aCategorySales) {
		this._categorySales = aCategorySales;
	}

	public java.util.List<java.util.Map<String, Object>> getCategorySales() {
		return this._categorySales;
	}
}