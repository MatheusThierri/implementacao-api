package com.algaworks.algatransit.api.model.output;

import com.algaworks.algatransit.domain.model.StatusVehicle;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class VehicleRepresentationModel {
    private Long id;
    private OwnerResumeModel owner;
    private String mark;
    private String model;
    private String numberPlate;
    private StatusVehicle status;
    private OffsetDateTime registrationDate;
    private OffsetDateTime seizureDate;
}
