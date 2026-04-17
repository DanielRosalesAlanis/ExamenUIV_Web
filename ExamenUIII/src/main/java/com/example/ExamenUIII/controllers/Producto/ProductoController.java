package com.example.ExamenUIII.controllers.Producto;
import com.example.ExamenUIII.controllers.Pedido.CreatePedidoDTO;
import com.example.ExamenUIII.models.Pedido.BeanPedido;
import com.example.ExamenUIII.models.Producto.BeanProducto;
import com.example.ExamenUIII.services.PedidoService;
import com.example.ExamenUIII.services.ProductoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@CrossOrigin({"/examen/producto"})
public class ProductoController {
    private ProductoService productoService;

    @GetMapping
    public List<BeanProducto> getProductos(){
        return productoService.findAll();
    }

    @PostMapping
    public BeanProducto createPedido
            (@RequestBody CreateProductoDTO data){
        return productoService.save(data);
    }

}