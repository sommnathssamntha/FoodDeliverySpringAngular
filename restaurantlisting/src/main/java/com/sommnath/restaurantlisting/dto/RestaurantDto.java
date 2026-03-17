package com.sommnath.restaurantlisting.dto;

import jakarta.validation.constraints.Null;

public record RestaurantDto(
        @Null(message = "Id must not be provided") Long id,
        String name,
        String address,
        String city,
        String restaurantDescription) {

}
