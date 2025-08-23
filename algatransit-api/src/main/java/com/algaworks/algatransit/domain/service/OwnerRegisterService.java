package com.algaworks.algatransit.domain.service;

import com.algaworks.algatransit.domain.exception.DomainException;
import com.algaworks.algatransit.domain.model.Owner;
import com.algaworks.algatransit.domain.repository.OwnerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
public class OwnerRegisterService {
    private final OwnerRepository ownerRepository;

    public Owner find(Long ownerId) {
        return ownerRepository.findById(ownerId)
                .orElseThrow(() -> new DomainException("Owner not found"));
    }

    @Transactional
    public Owner save(Owner owner) {
        boolean emailExists = ownerRepository.findByEmail(owner.getEmail()).filter(p -> !p.equals(owner)).isPresent();

        if (emailExists) {
            throw new DomainException("Email already taken");
        }
        return ownerRepository.save(owner);
    }

    @Transactional
    public void deleteById(Long id) {
        ownerRepository.deleteById(id);
    }
}
