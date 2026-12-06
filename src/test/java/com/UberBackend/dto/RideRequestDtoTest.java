package com.UberBackend.dto;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RideRequestDtoTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void acceptsDocumentedAddressProperties() throws Exception {
        RideRequestDto request = objectMapper.readValue("""
                {
                  "pickupAddress": "Central",
                  "dropoffAddress": "Airport"
                }
                """, RideRequestDto.class);

        assertEquals("Central", request.getPickUpAdress());
        assertEquals("Airport", request.getDropAdress());
    }

    @Test
    void acceptsLegacyMisspelledAddressProperties() throws Exception {
        RideRequestDto request = objectMapper.readValue("""
                {
                  "pickUpAdress": "Central",
                  "dropAdress": "Airport"
                }
                """, RideRequestDto.class);

        assertEquals("Central", request.getPickUpAdress());
        assertEquals("Airport", request.getDropAdress());
    }
}
