package com.example.ExamenUIII.services;

import com.example.ExamenUIII.controllers.Producto.CreateProductoDTO;
import com.example.ExamenUIII.models.Cliente.ProductoRepository;
import com.example.ExamenUIII.models.Producto.BeanProducto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {
    private ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<BeanProducto> findAll(){
        return productoRepository.findAll();
    }

    public BeanProducto save(CreateProductoDTO data){
        BeanProducto beanProducto = new BeanProducto();

        if(data.getName() == null){
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        beanProducto.setNombre(data.getName());

        return productoRepository.save(beanProducto);
    }
}
