package com.example.crud.dtos;

import com.example.crud.entities.Vehicle;

public record VehicleResponseDTO(
        Long id,
        String brand,
        String model,
        int year
) {
  public static VehicleResponseDTO fromEntity(Vehicle vehicle) {
    return new VehicleResponseDTO(vehicle.getId(), vehicle.getBrand(), vehicle.getModel(), vehicle.getYear());
  }
}
