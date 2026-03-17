package com.sommnath.restaurantlisting.repo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sommnath.restaurantlisting.entity.RestaurantEntity;

@Repository
public interface RestaurantRepo extends JpaRepository<RestaurantEntity, Long> {

    Page<RestaurantEntity> findAll(Pageable pageable);
}
