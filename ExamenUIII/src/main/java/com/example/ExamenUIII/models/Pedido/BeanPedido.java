package com.example.ExamenUIII.models.Pedido;

import com.example.ExamenUIII.models.Cliente.BeanCliente;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "PEDIDOS")
@Getter
@Setter
@NoArgsConstructor
public class BeanPedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;
    private String email;
    private int tipoCliente;
}
