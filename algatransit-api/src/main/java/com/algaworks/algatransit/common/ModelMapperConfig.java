package com.algaworks.algatransit.common;

import com.algaworks.algatransit.api.model.output.VehicleRepresentationModel;
import com.algaworks.algatransit.domain.model.Vehicle;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {
    @Bean
    public ModelMapper modelMapper() {
        var modelMapper = new ModelMapper();

        modelMapper.createTypeMap(Vehicle.class, VehicleRepresentationModel.class)
                .addMappings(mapper -> mapper.map(Vehicle::getPlate, VehicleRepresentationModel::setNumberPlate));

        return modelMapper;
    }
}
