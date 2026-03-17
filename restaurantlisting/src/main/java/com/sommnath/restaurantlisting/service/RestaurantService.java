package com.sommnath.restaurantlisting.service;

import java.util.Optional;

import org.springframework.data.domain.Page;

import com.sommnath.restaurantlisting.dto.RestaurantDto;

public interface RestaurantService {

    public RestaurantDto addRestaurant(RestaurantDto restaurantDto);

    public Optional<RestaurantDto> getRestaurantById(Long id);

    public Page<RestaurantDto> getAllRestaurants();

}
