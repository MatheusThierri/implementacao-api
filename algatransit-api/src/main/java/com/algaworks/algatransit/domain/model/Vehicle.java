package com.algaworks.algatransit.domain.model;

import com.algaworks.algatransit.domain.exception.DomainException;
import com.algaworks.algatransit.domain.validation.ValidationGroups;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.groups.ConvertGroup;
import jakarta.validation.groups.Default;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long id;

    @Valid
    @ConvertGroup(from = Default.class, to = ValidationGroups.OwnerId.class)
    @NotNull
    @ManyToOne
    private Owner owner;

    @NotBlank
    private String mark;

    @NotBlank
    private String model;

    @NotBlank
    @Pattern(regexp = "[A-Z]{3}[0-9][0-9A-Z][0-9]{2}")
    private String plate;

    @JsonProperty(access = Access.READ_ONLY)
    @Enumerated(EnumType.STRING)
    private StatusVehicle status;

    @JsonProperty(access = Access.READ_ONLY)
    private OffsetDateTime registrationDate;

    @JsonProperty(access = Access.READ_ONLY)
    private OffsetDateTime seizureDate;

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL)
    private List<Citation> citations = new ArrayList<>();

    public Citation addCitation(Citation citation) {
        citation.setViolationDate(OffsetDateTime.now());
        citation.setVehicle(this);
        getCitations().add(citation);

        return citation;
    }

    public void toSeize() {
        if(isSeized()) {
            throw new DomainException("Vehicle is already seized");
        }

        setStatus(StatusVehicle.SEIZED);
        setSeizureDate(OffsetDateTime.now());
    }

    public void removeSeized() {
        if(isNotSeized()) {
            throw new DomainException("Vehicle is not seized");
        }

        setStatus(StatusVehicle.REGULAR);
        setSeizureDate(null);
    }

    public boolean isSeized() {
        return StatusVehicle.SEIZED.equals(getStatus());
    }

    public boolean isNotSeized() {
        return !isSeized();
    }
}
