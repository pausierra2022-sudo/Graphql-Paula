package co.edu.poli.examplegraphql.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import co.edu.poli.examplegraphql.model.Producto;
import co.edu.poli.examplegraphql.services.ProductoService;

@Controller
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @QueryMapping
    public Producto getProductoById(@Argument String id) {
        return productoService.findById(id).orElse(null);
    }

    @QueryMapping
    public List<Producto> getAllProductos() {
        return productoService.findAll();
    }

    @MutationMapping
    public Producto createProducto(@Argument String id, @Argument String nombre, @Argument String descripcion, @Argument Double precio) {
        Producto producto = new Producto();
        producto.setId(id);
        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);

        return productoService.save(producto);
    }

    @MutationMapping
    public Producto updateProducto(@Argument String id, @Argument String nombre, @Argument String descripcion, @Argument Double precio) {
        return productoService.findById(id).map(producto -> {
            if (nombre != null)
                producto.setNombre(nombre);
            if (descripcion != null)
                producto.setDescripcion(descripcion);
            if (precio != null)
                producto.setPrecio(precio);
            return productoService.save(producto);
        }).orElse(null);
    }

    @MutationMapping
    public Producto deleteProducto(@Argument String id) {
        Optional<Producto> productoOpt = productoService.findById(id);
        if (productoOpt.isPresent()){
            Producto producto = productoOpt.get();
            productoService.deleteById(id);
            return producto;
        }
        return null;
    }

}
