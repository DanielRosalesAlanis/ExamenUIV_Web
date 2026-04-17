package com.example.ExamenUIII.controllers.Pedido;
import lombok.Data;

@Data
public class CreatePedidoDTO {
    private int id;
    private String fecha;
    private String cliente;
    private String producto;
    private int cantidad;
    private double total;
    private String estado;
}

