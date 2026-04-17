package com.example.ExamenUIII.controllers.Cliente;

import com.example.ExamenUIII.controllers.Pedido.CreatePedidoDTO;
import com.example.ExamenUIII.models.Cliente.BeanCliente;
import com.example.ExamenUIII.models.Pedido.BeanPedido;
import com.example.ExamenUIII.services.ClienteService;
import com.example.ExamenUIII.services.PedidoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@CrossOrigin({"*"})
public class ClienteController {
    private ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<BeanCliente> getClientes(){ return clienteService.findAll(); }

    @PostMapping
    public BeanCliente createCliente
            (@RequestBody CreateClienteDTO data){
        return clienteService.save(data);
    }
}
