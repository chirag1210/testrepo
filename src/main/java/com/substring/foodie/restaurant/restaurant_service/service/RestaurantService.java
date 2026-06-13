package com.substring.foodie.restaurant.restaurant_service.service;

import java.util.List;

import com.substring.foodie.restaurant.restaurant_service.dto.RestaurantDto;

public interface RestaurantService {

    RestaurantDto save(RestaurantDto dto);

    RestaurantDto update(RestaurantDto dto);

    RestaurantDto getById(String id);

    List<RestaurantDto> getByName(String name);

    List<RestaurantDto> getAll();

    void delete(String id);
}
