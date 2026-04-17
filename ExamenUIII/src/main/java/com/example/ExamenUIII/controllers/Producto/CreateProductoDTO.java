package com.example.ExamenUIII.controllers.Producto;

import lombok.Data;

@Data
public class CreateProductoDTO {
    private int id;
    private String name;
    private double precio;
    private int stock;
}
