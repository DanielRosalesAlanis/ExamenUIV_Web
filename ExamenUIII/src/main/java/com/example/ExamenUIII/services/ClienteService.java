package com.example.ExamenUIII.services;

import com.example.ExamenUIII.controllers.Cliente.CreateClienteDTO;
import com.example.ExamenUIII.models.Cliente.BeanCliente;
import com.example.ExamenUIII.models.Cliente.ClienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {
    private ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<BeanCliente> findAll(){
        return clienteRepository.findAll();
    }

    public BeanCliente save(CreateClienteDTO data){
        BeanCliente beanCliente = new BeanCliente();

        if(data.getNombre() == null){
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        beanCliente.setNombre(data.getNombre());

        return clienteRepository.save(beanCliente);
    }
}
