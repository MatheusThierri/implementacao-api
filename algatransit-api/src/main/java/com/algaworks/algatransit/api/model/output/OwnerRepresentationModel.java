package com.algaworks.algatransit.api.model.output;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OwnerRepresentationModel {
    private Long id;
    private String name;
    private String email;
    private String phone;
}
