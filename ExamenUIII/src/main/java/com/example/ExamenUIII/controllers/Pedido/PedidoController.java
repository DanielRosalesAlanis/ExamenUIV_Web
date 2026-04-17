package com.example.ExamenUIII.controllers.Pedido;

import com.example.ExamenUIII.models.Pedido.BeanPedido;
import com.example.ExamenUIII.services.ClienteService;
import com.example.ExamenUIII.services.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@CrossOrigin({"*"})
public class PedidoController {
    private PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public List<BeanPedido> getPedidos(){
        return pedidoService.findAll();
    }

    @PostMapping
    public BeanPedido createPedido
            (@RequestBody CreatePedidoDTO data){
        return pedidoService.save(data);
    }

}
