package com.example.ExamenUIII.models.Cliente;

import com.example.ExamenUIII.models.Pedido.BeanPedido;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "CLIENTES")
@Getter
@Setter
@NoArgsConstructor
public class BeanCliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;
    private String email;
    private int tipoCliente;

    @ManyToOne
    @JoinColumn(name = "ID_PEDIDO")
    private BeanPedido pedido;
}