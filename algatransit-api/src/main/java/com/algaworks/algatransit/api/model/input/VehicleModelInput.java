package com.algaworks.algatransit.api.model.input;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleModelInput {
    @NotBlank
    @Size(max = 20)
    private String mark;

    @NotBlank
    @Size(max = 20)
    private String model;

    @NotBlank
    @Pattern(regexp = "[A-Z]{3}[0-9][0-9A-Z][0-9]{2}")
    private String plate;

    @NotNull
    @Valid
    private OwnerIdModelInput owner;
}
