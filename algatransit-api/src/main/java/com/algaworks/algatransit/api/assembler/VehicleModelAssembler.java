package com.algaworks.algatransit.api.assembler;

import com.algaworks.algatransit.api.model.output.VehicleRepresentationModel;
import com.algaworks.algatransit.api.model.input.VehicleModelInput;
import com.algaworks.algatransit.domain.model.Vehicle;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Component
public class VehicleModelAssembler {
    private final ModelMapper modelMapper;

    public Vehicle toEntity(VehicleModelInput vehicleModelInput) {
        return modelMapper.map(vehicleModelInput, Vehicle.class);
    }

    public VehicleRepresentationModel toModel(Vehicle vehicle) {
        return modelMapper.map(vehicle, VehicleRepresentationModel.class);
    }

    public List<VehicleRepresentationModel> toCollectionModel(List<Vehicle> vehicles) {
        return vehicles.stream()
                .map(this::toModel)
                .collect(Collectors.toList());
    }
}
