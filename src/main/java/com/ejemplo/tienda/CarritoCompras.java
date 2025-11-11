package com.ejemplo.tienda;

import java.util.HashMap;
import java.util.Map;

public class CarritoCompras {
    private Map<Producto, Integer> items = new HashMap<>();

    public void agregarProducto(Producto producto, int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        if (cantidad > producto.getStock()) {
            throw new IllegalArgumentException("Stock insuficiente");
        }

        items.put(producto, items.getOrDefault(producto, 0) + cantidad);
    }

    public void eliminarProducto(Producto producto) {
        items.remove(producto);
    }

    public double calcularTotal() {
        return items.entrySet().stream()
                .mapToDouble(e -> e.getKey().getPrecio() * e.getValue())
                .sum();
    }

    public int getCantidadProductos() {
        return items.values().stream().mapToInt(Integer::intValue).sum();
    }

    public boolean estaVacio() {
        return items.isEmpty();
    }

    public void vaciar() {
        items.clear();
    }
}