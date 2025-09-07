package com.devsenior.Model;

import java.util.HashMap;
import java.util.Map;

import com.devsenior.Exception.ProductoNoEncontradoException;

public class Inventario {
    private Map<Integer, Producto> productos = new HashMap<>();

    public void agregarProducto(Producto p){
        productos.put(p.getId(), p);
    }

    public Producto buscarProducto(int id) throws ProductoNoEncontradoException{
        Producto p = productos.get(id);
        if (p == null){
            throw new ProductoNoEncontradoException("producto con id " + id + " no encontrado.");
        }
        return p;
    }
}
