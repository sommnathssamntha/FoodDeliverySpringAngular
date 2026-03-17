package com.sommnath.restaurantlisting.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.sommnath.restaurantlisting.dto.RestaurantDto;
import com.sommnath.restaurantlisting.entity.RestaurantEntity;

@Mapper
public interface RestaurantMapper {

    RestaurantMapper INSTANCE = Mappers.getMapper(RestaurantMapper.class);

    RestaurantEntity restaurantDtoToRestaurantEntity(RestaurantDto restaurantDto);

    RestaurantDto restaurantEntityToRestaurantDto(RestaurantEntity restaurantEntity);
}
