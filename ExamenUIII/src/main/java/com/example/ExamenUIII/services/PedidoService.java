package com.example.ExamenUIII.services;

import com.example.ExamenUIII.controllers.Pedido.CreatePedidoDTO;
import com.example.ExamenUIII.models.Pedido.BeanPedido;
import com.example.ExamenUIII.models.Pedido.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {
    private PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public List<BeanPedido> findAll(){
        return pedidoRepository.findAll();
    }

    public BeanPedido save(CreatePedidoDTO data){
        BeanPedido beanPedido = new BeanPedido();

        if(data.getCliente() == null){
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        beanPedido.setNombre(data.getCliente());

        return pedidoRepository.save(beanPedido);
    }
}
