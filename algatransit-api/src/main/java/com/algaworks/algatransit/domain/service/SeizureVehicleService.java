package com.algaworks.algatransit.domain.service;

import com.algaworks.algatransit.domain.model.StatusVehicle;
import com.algaworks.algatransit.domain.model.Vehicle;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
public class SeizureVehicleService {
    private final VehicleRegisterService vehicleRegisterService;

    @Transactional
    public void toSeize(Long vehicleId) {
        Vehicle vehicle = vehicleRegisterService.find(vehicleId);
        vehicle.toSeize();
    }

    @Transactional
    public void removeSeized(Long vehicleId) {
        Vehicle vehicle = vehicleRegisterService.find(vehicleId);
        vehicle.removeSeized();
    }
}
