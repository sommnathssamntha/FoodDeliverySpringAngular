package com.sommnath.restaurantlisting.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sommnath.restaurantlisting.dto.RestaurantDto;
import com.sommnath.restaurantlisting.serviceImpl.RestaurantServiceImpl;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController {

    private final RestaurantServiceImpl restaurantService;

    public RestaurantController(RestaurantServiceImpl restaurantService) {
        this.restaurantService = restaurantService;
    }

    @Operation(summary = "Fetch restaurant by ID")
    @GetMapping("/fetchRestaurantById")
    public ResponseEntity<RestaurantDto> getRestaurantById(@RequestParam String param) {
        Optional<RestaurantDto> restaurant = restaurantService.getRestaurantById(Long.parseLong(param));

        if (restaurant.isPresent()) {
            return ResponseEntity.ok(restaurant.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Fetch all restaurants")
    @GetMapping("/fetchAllRestaurants")
    public ResponseEntity<List<RestaurantDto>> getAllRestaurants(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        Page<RestaurantDto> restaurantPage = restaurantService.getAllRestaurants(pageable);
        return ResponseEntity.ok(restaurantPage.getContent());
    }

    @Operation(summary = "Add a new restaurant")
    @PostMapping("/addRestaurant")
    public ResponseEntity<RestaurantDto> addRestaurant(@RequestBody RestaurantDto restaurantDto) {

        RestaurantDto savedRestaurant = restaurantService.addRestaurant(restaurantDto);
        URI location = URI.create("/restaurant/fetchRestaurantById?param=" + savedRestaurant.id());
        return ResponseEntity.created(location).body(savedRestaurant);
    }

}
