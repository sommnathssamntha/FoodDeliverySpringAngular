package com.sommnath.restaurantlisting.serviceImpl;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.sommnath.restaurantlisting.dto.RestaurantDto;
import com.sommnath.restaurantlisting.mapper.RestaurantMapper;
import com.sommnath.restaurantlisting.repo.RestaurantRepo;
import com.sommnath.restaurantlisting.service.RestaurantService;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    private RestaurantRepo restaurantRepo;

    public RestaurantServiceImpl(RestaurantRepo restaurantRepo) {
        this.restaurantRepo = restaurantRepo;
    }

    public RestaurantDto addRestaurant(RestaurantDto restaurantDto) {
        return restaurantDto == null ? null
                : RestaurantMapper.INSTANCE.restaurantEntityToRestaurantDto(
                        restaurantRepo.save(RestaurantMapper.INSTANCE.restaurantDtoToRestaurantEntity(restaurantDto)));
    }

    public Optional<RestaurantDto> getRestaurantById(Long id) {
        return restaurantRepo.findById(id).map(RestaurantMapper.INSTANCE::restaurantEntityToRestaurantDto);
    }

    // public List<RestaurantDto> getAllRestaurants() {
    // return restaurantRepo.findAll().stream().map(restaurantEntity -> new
    // RestaurantDto(
    // restaurantEntity.getId(),
    // restaurantEntity.getName(),
    // restaurantEntity.getAddress(),
    // restaurantEntity.getCity(),
    // restaurantEntity.getRestaurantDescription())).toList();
    // }

    public Page<RestaurantDto> getAllRestaurants(Pageable pageable) {
        return restaurantRepo.findAll(pageable)
                .map(RestaurantMapper.INSTANCE::restaurantEntityToRestaurantDto);
    }
}
