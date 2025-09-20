package com.stockwise.service;

import com.stockwise.dto.AddressDto;
import com.stockwise.response.Response;

public interface AddressService {

	
	Response addAddress(AddressDto address);
	
	Response updateAddress(AddressDto newAddress);
}
