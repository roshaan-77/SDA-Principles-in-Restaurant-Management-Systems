package com.foodordering;

import java.util.List;
import java.math.BigDecimal;

class OfferService {
	private DatabaseModule _database;
	private AuthModule _authModule;
	/**
	 * DTOs used by this service
	 */
	private OfferCreate _offerCreateDto;
	private OfferResponse _offerResponseDto;

	public OfferService() {
		throw new UnsupportedOperationException();
	}

	public java.util.List<OfferResponse> getAllOffers() {
		throw new UnsupportedOperationException();
	}

	public java.util.List<OfferResponse> getActiveOffers() {
		throw new UnsupportedOperationException();
	}

	public OfferResponse createOffer(OfferCreate aOffer) {
		throw new UnsupportedOperationException();
	}

	public OfferResponse updateOffer(int aOfferId, OfferCreate aOffer) {
		throw new UnsupportedOperationException();
	}

	public void deleteOffer(int aOfferId) {
		throw new UnsupportedOperationException();
	}

	public OfferResponse validateOffer(String aOfferCode, BigDecimal aOrderAmount) {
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

	public void setOfferCreateDto(OfferCreate aOfferCreateDto) {
		this._offerCreateDto = aOfferCreateDto;
	}

	public OfferCreate getOfferCreateDto() {
		return this._offerCreateDto;
	}

	public void setOfferResponseDto(OfferResponse aOfferResponseDto) {
		this._offerResponseDto = aOfferResponseDto;
	}

	public OfferResponse getOfferResponseDto() {
		return this._offerResponseDto;
	}
}