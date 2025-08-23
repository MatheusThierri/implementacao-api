package com.algaworks.algatransit.domain.service;

import com.algaworks.algatransit.domain.model.Citation;
import com.algaworks.algatransit.domain.model.Vehicle;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
public class RegisterCitationService {
    private final VehicleRegisterService vehicleRegisterService;

    @Transactional
    public Citation register(Long vehicleId, Citation newCitation) {
        Vehicle vehicle = vehicleRegisterService.find(vehicleId);

        return vehicle.addCitation(newCitation);

    }
}
