package com.substring.foodie.restaurant.restaurant_service.dto;

import java.time.LocalTime;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RestaurantDto {
    private String id;
    private String name;
    private String address;
    private String phone;
    private List<String> photos;
    private boolean open;

    private LocalTime openTime;
    private LocalTime closeTime;

    private String about;
}
