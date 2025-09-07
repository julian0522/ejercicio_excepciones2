package com.devsenior;

import com.devsenior.Exception.PedidoException;
import com.devsenior.Model.Inventario;
import com.devsenior.Model.Pedido;
import com.devsenior.Model.Producto;

public class Main {
    public static void main(String[] args) {
        
        Inventario inventario = new Inventario();
        inventario.agregarProducto(new Producto("play5", 2_000_000d, 10));
        inventario.agregarProducto(new Producto("Pc", 5_300_000d, 3));
        inventario.agregarProducto(new Producto("Psp", 500_000d, 6));

        Pedido pedido = new Pedido(inventario);
        
        try {
            pedido.procesarPedido("pedidos.csv");
        } catch (PedidoException e) {
            System.err.println("Ocurrió un problema al procesar pedidos: " + e.getMessage());
            e.printStackTrace();
        }

    }
}