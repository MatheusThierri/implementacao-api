package com.algaworks.algatransit.api.assembler;

import com.algaworks.algatransit.api.model.input.CitationModelInput;
import com.algaworks.algatransit.api.model.output.CitationRepresentationModel;
import com.algaworks.algatransit.domain.model.Citation;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@Component
public class CitationAssembler {
    private final ModelMapper modelMapper;

    public Citation toEntity(CitationModelInput citationModelInput) {
        return modelMapper.map(citationModelInput, Citation.class);
    }

    public CitationRepresentationModel toModel(Citation citation) {
        return modelMapper.map(citation, CitationRepresentationModel.class);
    }

    public List<CitationRepresentationModel> toCollectionModel(List<Citation> citations) {
        return citations.stream()
                .map(this::toModel)
                .collect(Collectors.toList());
    }
}
