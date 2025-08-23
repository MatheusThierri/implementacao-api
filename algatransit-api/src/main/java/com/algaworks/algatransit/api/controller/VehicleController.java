package com.algaworks.algatransit.api.controller;

import com.algaworks.algatransit.api.assembler.VehicleModelAssembler;
import com.algaworks.algatransit.api.model.output.VehicleRepresentationModel;
import com.algaworks.algatransit.api.model.input.VehicleModelInput;
import com.algaworks.algatransit.domain.model.Vehicle;
import com.algaworks.algatransit.domain.repository.VehicleRepository;
import com.algaworks.algatransit.domain.service.SeizureVehicleService;
import com.algaworks.algatransit.domain.service.VehicleRegisterService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    private final VehicleRepository vehicleRepository;
    private final VehicleRegisterService vehicleRegisterService;
    private final VehicleModelAssembler vehicleModelAssembler;
    private final SeizureVehicleService seizureVehicleService;

    @GetMapping
    public List<VehicleRepresentationModel> getVehicles() {
        return vehicleModelAssembler.toCollectionModel(vehicleRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleRepresentationModel> getVehicleById(@PathVariable Long id) {
        return vehicleRepository.findById(id)
                .map(vehicleModelAssembler::toModel)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehicleRepresentationModel createVehicle(@Valid @RequestBody VehicleModelInput vehicleModelInput) {
        Vehicle newVehicle = vehicleModelAssembler.toEntity(vehicleModelInput);
        Vehicle createdVehicle = vehicleRegisterService.create(newVehicle);

        return vehicleModelAssembler.toModel(createdVehicle);
    }

    @PutMapping("/{vehicleId}/seize")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void toSeize(@PathVariable Long vehicleId) {
        seizureVehicleService.toSeize(vehicleId);
    }

    @DeleteMapping("/{vehicleId}/seize")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeSeized(@PathVariable Long vehicleId) {
        seizureVehicleService.removeSeized(vehicleId);
    }
}
