package com.example.crud.services;

import com.example.crud.dtos.VehicleRequestDTO;
import com.example.crud.dtos.VehicleResponseDTO;
import com.example.crud.entities.Vehicle;
import com.example.crud.reporistories.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

  private final VehicleRepository repository;

  public VehicleService(VehicleRepository repository) {
    this.repository = repository;
  }

  public List<VehicleResponseDTO> findAll() {
    return repository.findAll()
            .stream()
            .map(VehicleResponseDTO::fromEntity)
            .toList();
  }

  public VehicleResponseDTO findById(Long id) {
    Vehicle vehicleData = this.repository.findById(id).orElseThrow();
    return VehicleResponseDTO.fromEntity(vehicleData);
  }

  public VehicleResponseDTO create(VehicleRequestDTO data) {
    Vehicle vehicle = new Vehicle(data.brand(), data.model(), data.year());
    System.out.println(vehicle);
    Vehicle saved = repository.save(vehicle);

    return VehicleResponseDTO.fromEntity(saved);
  }

  public VehicleResponseDTO update(Long id, VehicleRequestDTO data) {
    Vehicle vehicle = repository.findById(id).orElseThrow();

    vehicle.setBrand(data.brand());
    vehicle.setModel(data.model());
    vehicle.setYear(data.year());

    Vehicle updatedVehicle = repository.save((vehicle));

    return VehicleResponseDTO.fromEntity(updatedVehicle);
  }

  public void delete(Long id) {
    repository.deleteById(id);
  }
}

