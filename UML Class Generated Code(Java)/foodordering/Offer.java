package com.foodordering;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

class Offer {
	private Integer _offerId;
	private String _offerCode;
	private String _offerName;
	private String _description;
	private String _discountType;
	private BigDecimal _discountValue;
	private BigDecimal _minimumOrderAmount;
	private Date _startDate;
	private Date _endDate;
	private Boolean _isActive;
	private Date _createdAt;
	/**
	 * Relationships
	 */
	private java.util.Vector<OrderHeader> _orders;

	public Offer() {
		throw new UnsupportedOperationException();
	}

	public java.util.List<OrderHeader> getOrders() {
		throw new UnsupportedOperationException();
	}

	public void setOrders(java.util.List<OrderHeader> aOrders) {
		throw new UnsupportedOperationException();
	}

	public void setOfferId(Integer aOfferId) {
		this._offerId = aOfferId;
	}

	public Integer getOfferId() {
		return this._offerId;
	}

	public void setOfferCode(String aOfferCode) {
		this._offerCode = aOfferCode;
	}

	public String getOfferCode() {
		return this._offerCode;
	}

	public void setOfferName(String aOfferName) {
		this._offerName = aOfferName;
	}

	public String getOfferName() {
		return this._offerName;
	}

	public void setDescription(String aDescription) {
		this._description = aDescription;
	}

	public String getDescription() {
		return this._description;
	}

	public void setDiscountType(String aDiscountType) {
		this._discountType = aDiscountType;
	}

	public String getDiscountType() {
		return this._discountType;
	}

	public void setDiscountValue(BigDecimal aDiscountValue) {
		this._discountValue = aDiscountValue;
	}

	public BigDecimal getDiscountValue() {
		return this._discountValue;
	}

	public void setMinimumOrderAmount(BigDecimal aMinimumOrderAmount) {
		this._minimumOrderAmount = aMinimumOrderAmount;
	}

	public BigDecimal getMinimumOrderAmount() {
		return this._minimumOrderAmount;
	}

	public void setStartDate(Date aStartDate) {
		this._startDate = aStartDate;
	}

	public Date getStartDate() {
		return this._startDate;
	}

	public void setEndDate(Date aEndDate) {
		this._endDate = aEndDate;
	}

	public Date getEndDate() {
		return this._endDate;
	}

	public void setIsActive(Boolean aIsActive) {
		this._isActive = aIsActive;
	}

	public Boolean getIsActive() {
		return this._isActive;
	}

	public void setCreatedAt(Date aCreatedAt) {
		this._createdAt = aCreatedAt;
	}

	public Date getCreatedAt() {
		return this._createdAt;
	}
}