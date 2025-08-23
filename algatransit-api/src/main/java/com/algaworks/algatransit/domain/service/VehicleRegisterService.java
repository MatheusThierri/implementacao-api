package com.algaworks.algatransit.domain.service;

import com.algaworks.algatransit.domain.exception.DomainException;
import com.algaworks.algatransit.domain.exception.EntityNotFoundException;
import com.algaworks.algatransit.domain.model.Owner;
import com.algaworks.algatransit.domain.model.StatusVehicle;
import com.algaworks.algatransit.domain.model.Vehicle;
import com.algaworks.algatransit.domain.repository.VehicleRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@AllArgsConstructor
@Service
public class VehicleRegisterService {
    private final VehicleRepository vehicleRepository;
    private final OwnerRegisterService ownerRegisterService;

    public Vehicle find(Long vehicleId) {
        return vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new EntityNotFoundException("Vehicle not found"));
    }
    @Transactional
    public Vehicle create(Vehicle newVehicle) {
        if(newVehicle.getId() != null){
            throw new DomainException("Vehicle already exists");
        }

        boolean plateInUse = vehicleRepository.findByPlate(newVehicle.getPlate())
                .filter(vehicle -> !vehicle.equals(newVehicle))
                .isPresent();

        if (plateInUse) {
            throw new DomainException("Plate: " + newVehicle.getPlate() + " already exists");
        }

        Owner owner = ownerRegisterService.find(newVehicle.getOwner().getId());

        newVehicle.setStatus(StatusVehicle.REGULAR);
        newVehicle.setRegistrationDate(OffsetDateTime.now());
        newVehicle.setOwner(owner);
        return vehicleRepository.save(newVehicle);
    }
}
