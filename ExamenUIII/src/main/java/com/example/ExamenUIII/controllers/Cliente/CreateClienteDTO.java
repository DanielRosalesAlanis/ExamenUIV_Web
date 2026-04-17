package com.example.ExamenUIII.controllers.Cliente;

import lombok.Data;

@Data
public class CreateClienteDTO {
    private int id;
    private String nombre;
    private String email;
    private String tipoCliente;
}
