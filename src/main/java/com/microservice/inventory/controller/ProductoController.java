package com.microservice.inventory.controller;

import com.microservice.inventory.model.Producto;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/productos")
public class ProductoController {
    private List<Producto> inventario = new ArrayList<>();

    @GetMapping
    public List<Producto> obtenerProductos() {
        return inventario;
    }

    @PostMapping
    public Producto agregarProducto(@RequestBody Producto producto) {
        inventario.add(producto);
        return producto;
    }
}
