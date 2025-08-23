package com.algaworks.algatransit.api.assembler;

import com.algaworks.algatransit.api.model.input.OwnerModelInput;
import com.algaworks.algatransit.api.model.output.OwnerRepresentationModel;
import com.algaworks.algatransit.domain.model.Owner;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Component
public class OwnerAssembler {
    private final ModelMapper modelMapper;

    public Owner toEntity(OwnerModelInput ownerModelInput) {
        return modelMapper.map(ownerModelInput, Owner.class);
    }

    public OwnerRepresentationModel toModel(Owner owner) {
        return modelMapper.map(owner, OwnerRepresentationModel.class);
    }

    public List<OwnerRepresentationModel> toCollectionModel(List<Owner> owners) {
        return owners.stream()
                .map(this::toModel)
                .collect(Collectors.toList());
    }
}
