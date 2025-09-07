# Procesamiento de Pedidos en un E-commerce

## Clase **Producto**
- Atributos:  
  - `id`  
  - `nombre`  
  - `precio`  

---

## Clase **Inventario**
- Método:  
  - `buscarProducto(int id)`  
    - Lanza **`ProductoNoEncontradoException`** (unchecked).  

---

## Clase **Pedido**
1. Valida que el producto exista en inventario.  
2. Valida que haya stock.  
   - Si no hay, lanza **`StockInsuficienteException`**.  
3. Método **`procesarPedido()`**:  
   - Lee datos de un archivo (**checked exception**).  
   - Convierte *strings* a números (puede lanzar **`NumberFormatException`**).  
   - Si ocurre cualquier problema, lanza un **`PedidoException`** (wrapper).  
   - Usa **try-with-resources** para leer pedidos desde archivo CSV.  
