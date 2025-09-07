package com.devsenior.Model;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import com.devsenior.Exception.PedidoException;
import com.devsenior.Exception.ProductoNoEncontradoException;
import com.devsenior.Exception.StockInsuficienteException;

public class Pedido {
    private Inventario inventario;

    public Pedido(Inventario inventario) {
        this.inventario = inventario;
    }

    public void procesarPedido(String rutaArchivo) throws PedidoException {
        // Inicializamos una lista donde se van a guardar las excepciones que ocurran al procesar cada línea del archivo
        // Esto es para no detenerse en el primer error, sino acumularlos y reportarlos todos despues
        List<Exception> errores = new ArrayList<>();

        // try-with-resources para cerrar automáticamente el recurso
        try (BufferedReader br = Files.newBufferedReader(Paths.get(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                try {
                    // CSV esperado: idProducto,cantidad
                    String[] partes = linea.split(",");
                    int idProducto = Integer.parseInt(partes[0]);
                    int cantidad = Integer.parseInt(partes[1]);

                    Producto producto = inventario.buscarProducto(idProducto);
                    producto.reducirStock(cantidad);

                    System.out.println("Pedido procesado: " + cantidad + " x " + producto.getNombre());

                    //Si ocurre cualquier excepción al procesar esa línea, en lugar de detener el programa, 
                    //se guarda un PedidoException en la lista errores.
                } catch (NumberFormatException e) {
                    errores.add(new PedidoException("Error al convertir datos numéricos en: " + linea, e));
                } catch (ProductoNoEncontradoException | StockInsuficienteException e) {
                    errores.add(new PedidoException("Error en el pedido: " + linea, e) );
                }
            }
        } catch (IOException e) {
            throw new PedidoException("Error al leer archivo de pedidos", e);
        }

        /*
         * Si la lista errores no está vacía, significa que hubo pedidos inválidos.
         * Se crea un PedidoException general con el mensaje "Se encontraron errores al procesar pedidos".
         * Se agregan todas las excepciones individuales como suppressed exceptions (addSuppressed).
         * Finalmente, se lanza este PedidoException
         * 
         ! Suppressed exceptions = excepciones adicionales que acompañan a una excepción principal.
         ! Se usan para no perder información cuando ocurren varios errores.
         ! Se acceden con getSuppressed().
         ? por eso usamos excepciones suprimidas las cuales son las excepciones que puede lanzar la lectura del archivo y esas excepcioens
         ? las guardamos en una excepcion principal que es la que al final se propaga para no perder la informcaion ni el origen de los errores
         ? se tomo este enfoque para que el programa no se pare cuando salte la primer excepcion si no que procese todo el archivo y regrese todos
         ? los posibles errorres encontrados para luego guardarlos en un log y asi dejar trazabilidad de los mismos
         */
        if (!errores.isEmpty()) {
            // puedes lanzar una sola excepción con todas dentro
            PedidoException pe = new PedidoException("Se encontraron errores al procesar pedidos", null);
            for (Exception e : errores) {
                pe.addSuppressed(e); // ✅ añade todas como "suppressed"
            }
            throw pe;
        }
    }
}
