package com.substring.foodie.restaurant.restaurant_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.substring.foodie.restaurant.restaurant_service.entities.Restaurant;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, String> {
   java.util.ArrayList<Restaurant> findByName(String name);
}
