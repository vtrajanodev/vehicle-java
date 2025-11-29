package com.example.crud.controller;

import com.example.crud.dtos.VehicleRequestDTO;
import com.example.crud.dtos.VehicleResponseDTO;
import com.example.crud.services.VehicleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

  public final VehicleService vehicleService;

  public VehicleController(VehicleService vehicleService) {
    this.vehicleService = vehicleService;
  }

  @GetMapping()
  public ResponseEntity<List<VehicleResponseDTO>> findAll() {
    return ResponseEntity.ok(vehicleService.findAll());
  }

  @GetMapping("/{id}")
  public ResponseEntity<VehicleResponseDTO> findById(@PathVariable Long id) {
    return ResponseEntity.ok(vehicleService.findById(id));
  }

  @PostMapping
  public ResponseEntity<VehicleResponseDTO> create(@RequestBody VehicleRequestDTO data) {
    return ResponseEntity.ok(vehicleService.create(data));
  }

  @PutMapping("/{id}")
  public ResponseEntity<VehicleResponseDTO> update(@PathVariable Long id, @RequestBody VehicleRequestDTO vehicle) {
    return ResponseEntity.ok(vehicleService.update(id, vehicle));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<List<VehicleResponseDTO>> delete(@PathVariable Long id) {
    vehicleService.delete(id);

    List<VehicleResponseDTO> vehicles = vehicleService.findAll();

    return ResponseEntity.ok(vehicles);
  }
}
