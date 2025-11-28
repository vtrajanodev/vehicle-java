package com.example.crud.services;

import com.example.crud.dtos.VehicleDTO;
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

    public List<Vehicle> findAll() {
        return this.repository.findAll();
    }

    public Vehicle findById(Long id) {
        return this.repository.findById(id).orElseThrow();
    }

    public Vehicle create(VehicleDTO data) {
        Vehicle vehicle = new Vehicle(data.brand(), data.model(), data.year());
        return repository.save(vehicle);
    }
}
