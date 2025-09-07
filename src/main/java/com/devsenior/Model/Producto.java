package com.devsenior.Model;

import com.devsenior.Exception.StockInsuficienteException;

public class Producto {
    // Variable estatica compartida por todas las instancias creadas
    private static int contadorId = 0;

    private Integer id;
    private String nombre;
    private Double precio;
    private Integer stock;

    public Producto( String nombre, Double precio, Integer stock){
        this.id = ++contadorId;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public void reducirStock(int cantidad) throws StockInsuficienteException{
        if (cantidad > stock){
            throw new StockInsuficienteException("Stock insuficiente para producto: " + nombre);
        }
        stock -= cantidad;
    }

}
