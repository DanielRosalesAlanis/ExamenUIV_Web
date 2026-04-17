package com.example.ExamenUIII.models.Pedido;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidoRepository
        extends JpaRepository<BeanPedido, Integer> {
}
