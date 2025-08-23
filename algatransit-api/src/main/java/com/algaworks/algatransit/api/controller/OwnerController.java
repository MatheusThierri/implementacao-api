package com.algaworks.algatransit.api.controller;

import com.algaworks.algatransit.api.assembler.OwnerAssembler;
import com.algaworks.algatransit.api.model.input.OwnerModelInput;
import com.algaworks.algatransit.api.model.output.OwnerRepresentationModel;
import com.algaworks.algatransit.domain.exception.DomainException;
import com.algaworks.algatransit.domain.model.Owner;
import com.algaworks.algatransit.domain.repository.OwnerRepository;
import com.algaworks.algatransit.domain.service.OwnerRegisterService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/owners")
public class OwnerController {
    private final OwnerRegisterService ownerRegisterService;
    private final OwnerRepository ownerRepository;
    private final OwnerAssembler ownerAssembler;

    @GetMapping
    public List<OwnerRepresentationModel> getOwners() {
        return ownerAssembler.toCollectionModel(ownerRepository.findAll());
    }

    @GetMapping("/name/{name}")
    public List<Owner> getOwnerByName(@PathVariable String name) {
        return ownerRepository.findByName(name);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<OwnerRepresentationModel> getOwnerById(@PathVariable Long id) {
        return ownerRepository.findById(id)
                .map(ownerAssembler::toModel)
                .map(owner -> ResponseEntity.ok(owner))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OwnerRepresentationModel createOwner(@Valid @RequestBody OwnerModelInput ownerModelInput) {
        Owner newOwner = ownerAssembler.toEntity(ownerModelInput);
        Owner ownerCreated = ownerRegisterService.save(newOwner);

        return ownerAssembler.toModel(ownerCreated);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OwnerRepresentationModel> updateOwner(@Valid @PathVariable Long id, @RequestBody Owner owner) {
        if (!ownerRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        owner.setId(id);
        Owner ownerUpdated = ownerRegisterService.save(owner);

        return ResponseEntity.ok(ownerAssembler.toModel(ownerUpdated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOwner(@PathVariable Long id) {
        if (!ownerRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        ownerRegisterService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
