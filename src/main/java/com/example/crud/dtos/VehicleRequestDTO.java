package com.example.crud.dtos;

import com.example.crud.entities.Vehicle;

public record VehicleRequestDTO(String model, String brand, int year) { }
