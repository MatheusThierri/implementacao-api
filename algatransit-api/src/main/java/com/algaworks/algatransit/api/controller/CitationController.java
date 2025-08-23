package com.algaworks.algatransit.api.controller;

import com.algaworks.algatransit.api.assembler.CitationAssembler;
import com.algaworks.algatransit.api.model.input.CitationModelInput;
import com.algaworks.algatransit.api.model.output.CitationRepresentationModel;
import com.algaworks.algatransit.domain.model.Citation;
import com.algaworks.algatransit.domain.model.Vehicle;
import com.algaworks.algatransit.domain.service.RegisterCitationService;
import com.algaworks.algatransit.domain.service.VehicleRegisterService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/vehicles/{vehicleId}/citations")
public class CitationController {
    private final CitationAssembler citationAssembler;
    private final RegisterCitationService registerCitationService;
    private final VehicleRegisterService vehicleRegisterService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CitationRepresentationModel register(@PathVariable Long vehicleId, @Valid @RequestBody CitationModelInput citationModelInput) {
        Citation newCitation = citationAssembler.toEntity(citationModelInput);
        Citation citationRegistered = registerCitationService.register(vehicleId, newCitation);

        return citationAssembler.toModel(citationRegistered);
    }

    @GetMapping
    public List<CitationRepresentationModel> findAll(@PathVariable Long vehicleId) {
        Vehicle vehicle = vehicleRegisterService.find(vehicleId);
        return citationAssembler.toCollectionModel(vehicle.getCitations());
    }
}
