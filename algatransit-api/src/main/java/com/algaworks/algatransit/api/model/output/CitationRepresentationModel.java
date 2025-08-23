package com.algaworks.algatransit.api.model.output;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@Setter
public class CitationRepresentationModel {
    private Long id;
    private String description;
    private BigDecimal fineAmount;
    private OffsetDateTime violationDate;
}
