package com.smartsalon.api.dtos;

import lombok.Data;

@Data
public class ClientesDTO {
    private Long id;
    private String nome;
    private String email;
    private String telefone;
}
