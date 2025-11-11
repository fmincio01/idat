package tienda;

import com.ejemplo.tienda.CarritoCompras;
import com.ejemplo.tienda.Producto;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class CarritoComprasTest {

    private CarritoCompras carrito;
    private Producto laptop;
    private Producto mouse;

    @BeforeEach
    void setUp() {
        carrito = new CarritoCompras();
        laptop = new Producto("Laptop Dell", 1200.0, 5);
        mouse = new Producto("Mouse Logitech", 25.0, 20);
    }

    @Test
    @DisplayName("Carrito nuevo está vacío")
    void testCarritoNuevoVacio() {
        assertTrue(carrito.estaVacio());
        assertEquals(0, carrito.getCantidadProductos());
    }

    @Test
    @DisplayName("Agregar producto al carrito")
    void testAgregarProducto() {
        carrito.agregarProducto(laptop, 2);

        assertFalse(carrito.estaVacio());
        assertEquals(2, carrito.getCantidadProductos());
    }

    @Test
    @DisplayName("Calcular total correctamente")
    void testCalcularTotal() {
        carrito.agregarProducto(laptop, 1);  // 1200
        carrito.agregarProducto(mouse, 2);   // 50

        assertEquals(1250.0, carrito.calcularTotal());
    }

    @Test
    @DisplayName("No permitir cantidad negativa")
    void testCantidadNegativa() {
        assertThrows(IllegalArgumentException.class,
                () -> carrito.agregarProducto(laptop, -1));
    }

    @Test
    @DisplayName("No permitir agregar más del stock disponible")
    void testStockInsuficiente() {
        assertThrows(IllegalArgumentException.class,
                () -> carrito.agregarProducto(laptop, 10));
    }

    @Test
    @DisplayName("Eliminar producto del carrito")
    void testEliminarProducto() {
        carrito.agregarProducto(laptop, 1);
        carrito.agregarProducto(mouse, 2);

        carrito.eliminarProducto(laptop);

        assertEquals(2, carrito.getCantidadProductos());
        assertEquals(50.0, carrito.calcularTotal());
    }

    @Test
    @DisplayName("Vaciar carrito")
    void testVaciarCarrito() {
        carrito.agregarProducto(laptop, 1);
        carrito.agregarProducto(mouse, 2);

        carrito.vaciar();

        assertTrue(carrito.estaVacio());
        assertEquals(0.0, carrito.calcularTotal());
    }

    @Nested
    @DisplayName("Pruebas de integración del carrito")
    class IntegracionCarritoTest {

        @Test
        @DisplayName("Flujo completo de compra")
        void testFlujoCompletoCompra() {
            // Agregar productos
            carrito.agregarProducto(laptop, 2);
            carrito.agregarProducto(mouse, 3);

            // Verificar estado
            assertAll(
                    () -> assertEquals(5, carrito.getCantidadProductos()),
                    () -> assertEquals(2475.0, carrito.calcularTotal()),
                    () -> assertFalse(carrito.estaVacio())
            );

            // Eliminar un producto
            carrito.eliminarProducto(mouse);

            assertEquals(2400.0, carrito.calcularTotal());
        }
    }
}