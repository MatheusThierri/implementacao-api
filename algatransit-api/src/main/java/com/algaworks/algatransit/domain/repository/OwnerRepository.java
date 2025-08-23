package com.algaworks.algatransit.domain.repository;

import com.algaworks.algatransit.domain.model.Owner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OwnerRepository extends JpaRepository<Owner, Long> {
    List<Owner> findByName(String name); // When using Containing after the property name in a method inside a Repository interface, it works like an SQL LIKE %value%, returning all strings that contain the given input.
    Optional<Owner> findByEmail(String email);
}
