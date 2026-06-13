package com.substring.foodie.restaurant.restaurant_service.service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.substring.foodie.restaurant.restaurant_service.dto.RestaurantDto;
import com.substring.foodie.restaurant.restaurant_service.entities.Restaurant;
import com.substring.foodie.restaurant.restaurant_service.repository.RestaurantRepository;

@Service
@Transactional
public class RestaurantServiceImpl implements RestaurantService{

    private final RestaurantRepository restaurantRepository;

    public RestaurantServiceImpl(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public RestaurantDto save(RestaurantDto dto) {
        if (dto == null) {
            throw new IllegalArgumentException("Restaurant DTO must not be null");
        }

        Restaurant restaurant = toEntity(dto);
        Restaurant saved = restaurantRepository.save(restaurant);
        return toDto(saved);
    }

    public RestaurantDto update(RestaurantDto dto) {
        if (dto == null || dto.getId() == null || dto.getId().isBlank()) {
            throw new IllegalArgumentException("Restaurant id is required for update");
        }

        Restaurant restaurant = restaurantRepository.findById(dto.getId())
                .orElseThrow(() -> new NoSuchElementException("Restaurant not found with id: " + dto.getId()));

        copyDtoToEntity(dto, restaurant);
        Restaurant updated = restaurantRepository.save(restaurant);
        return toDto(updated);
    }

    public RestaurantDto getById(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Restaurant id must not be blank");
        }

        return restaurantRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new NoSuchElementException("Restaurant not found with id: " + id));
    }

    public List<RestaurantDto> getByName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Restaurant name must not be blank");
        }

        return restaurantRepository.findByName(name).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<RestaurantDto> getAll() {
        return restaurantRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public void delete(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Restaurant id must not be blank");
        }

        if (!restaurantRepository.existsById(id)) {
            throw new NoSuchElementException("Restaurant not found with id: " + id);
        }

        restaurantRepository.deleteById(id);
    }

    private Restaurant toEntity(RestaurantDto dto) {
        Restaurant restaurant = new Restaurant();
        copyDtoToEntity(dto, restaurant);
        return restaurant;
    }

    private void copyDtoToEntity(RestaurantDto dto, Restaurant entity) {
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setAddress(dto.getAddress());
        entity.setPhone(dto.getPhone());
        entity.setOpen(dto.isOpen());
        entity.setOpenTime(dto.getOpenTime());
        entity.setCloseTime(dto.getCloseTime());
        entity.setAbout(dto.getAbout());

        if (dto.getPhotos() == null) {
            entity.setPhotos(new ArrayList<>());
        } else {
            entity.setPhotos(new ArrayList<>(dto.getPhotos()));
        }
    }

    private RestaurantDto toDto(Restaurant entity) {
        RestaurantDto dto = new RestaurantDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setAddress(entity.getAddress());
        dto.setPhone(entity.getPhone());
        dto.setOpen(entity.isOpen());
        dto.setOpenTime(entity.getOpenTime());
        dto.setCloseTime(entity.getCloseTime());
        dto.setAbout(entity.getAbout());

        if (entity.getPhotos() == null) {
            dto.setPhotos(new ArrayList<>());
        } else {
            dto.setPhotos(new ArrayList<>(entity.getPhotos()));
        }

        return dto;
    }
}
