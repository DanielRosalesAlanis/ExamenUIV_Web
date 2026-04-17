package com.example.ExamenUIII.models.Producto;

import com.example.ExamenUIII.models.Pedido.BeanPedido;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "PRODUCTOS")
@Getter
@Setter
@NoArgsConstructor
public class BeanProducto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;
    private String precio;
    private int stock;

    @ManyToOne
    @JoinColumn(name = "ID_PEDIDO")
    private BeanPedido pedido;

}
