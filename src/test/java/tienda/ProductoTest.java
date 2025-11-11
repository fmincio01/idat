package tienda;

import com.ejemplo.tienda.Producto;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class ProductoTest {

    private Producto producto;

    @BeforeEach
    void setUp() {
        producto = new Producto("Laptop Dell", 1200.0, 10);
    }

    @Test
    @DisplayName("Crear producto con datos válidos")
    void testCrearProductoValido() {
        assertAll(
                () -> assertEquals("Laptop Dell", producto.getNombre()),
                () -> assertEquals(1200.0, producto.getPrecio()),
                () -> assertEquals(10, producto.getStock()),
                () -> assertTrue(producto.isActivo())
        );
    }

    @Test
    @DisplayName("Crear producto con categoría")
    void testCrearProductoConCategoria() {
        Producto productoConCategoria = new Producto("Mouse", 25.0, 50, "Accesorios");

        assertAll(
                () -> assertEquals("Mouse", productoConCategoria.getNombre()),
                () -> assertEquals("Accesorios", productoConCategoria.getCategoria()),
                () -> assertEquals(25.0, productoConCategoria.getPrecio())
        );
    }

    @Test
    @DisplayName("No permitir nombre vacío")
    void testNombreVacio() {
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> new Producto("", 100.0, 5));

        assertEquals("El nombre no puede estar vacío", exception.getMessage());
    }

    @Test
    @DisplayName("No permitir nombre nulo")
    void testNombreNulo() {
        assertThrows(IllegalArgumentException.class,
                () -> new Producto(null, 100.0, 5));
    }

    @ParameterizedTest
    @DisplayName("No permitir precio negativo")
    @ValueSource(doubles = {-1.0, -100.0, -0.01})
    void testPrecioNegativo(double precio) {
        assertThrows(IllegalArgumentException.class,
                () -> new Producto("Test", precio, 5));
    }

    @ParameterizedTest
    @DisplayName("No permitir stock negativo")
    @ValueSource(ints = {-1, -10, -100})
    void testStockNegativo(int stock) {
        assertThrows(IllegalArgumentException.class,
                () -> new Producto("Test", 100.0, stock));
    }

    @Test
    @DisplayName("Reducir stock correctamente")
    void testReducirStock() {
        producto.reducirStock(3);

        assertEquals(7, producto.getStock());
    }

    @Test
    @DisplayName("No permitir reducir más stock del disponible")
    void testReducirStockExcesivo() {
        Exception exception = assertThrows(IllegalStateException.class,
                () -> producto.reducirStock(15));

        assertEquals("Stock insuficiente", exception.getMessage());
    }

    @Test
    @DisplayName("No permitir reducir cantidad negativa o cero")
    void testReducirCantidadInvalida() {
        assertThrows(IllegalArgumentException.class,
                () -> producto.reducirStock(0));
        assertThrows(IllegalArgumentException.class,
                () -> producto.reducirStock(-5));
    }

    @Test
    @DisplayName("Aumentar stock correctamente")
    void testAumentarStock() {
        producto.aumentarStock(5);

        assertEquals(15, producto.getStock());
    }

    @Test
    @DisplayName("No permitir aumentar cantidad negativa o cero")
    void testAumentarCantidadInvalida() {
        assertThrows(IllegalArgumentException.class,
                () -> producto.aumentarStock(0));
        assertThrows(IllegalArgumentException.class,
                () -> producto.aumentarStock(-5));
    }

    @Test
    @DisplayName("Modificar precio del producto")
    void testModificarPrecio() {
        producto.setPrecio(1500.0);

        assertEquals(1500.0, producto.getPrecio());
    }

    @Test
    @DisplayName("No permitir establecer precio negativo")
    void testEstablecerPrecioNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> producto.setPrecio(-100));
    }

    @Test
    @DisplayName("Desactivar producto")
    void testDesactivarProducto() {
        producto.desactivar();

        assertFalse(producto.isActivo());
    }

    @Test
    @DisplayName("Activar producto")
    void testActivarProducto() {
        producto.desactivar();
        producto.activar();

        assertTrue(producto.isActivo());
    }

    @ParameterizedTest
    @DisplayName("Calcular precio con descuento")
    @CsvSource({
            "10, 1080.0",
            "25, 900.0",
            "50, 600.0",
            "0, 1200.0",
            "100, 0.0"
    })
    void testCalcularPrecioConDescuento(double descuento, double esperado) {
        double precioFinal = producto.calcularPrecioConDescuento(descuento);

        assertEquals(esperado, precioFinal, 0.01);
    }

    @Test
    @DisplayName("No permitir descuento mayor a 100")
    void testDescuentoExcesivo() {
        assertThrows(IllegalArgumentException.class,
                () -> producto.calcularPrecioConDescuento(101));
    }

    @Test
    @DisplayName("No permitir descuento negativo")
    void testDescuentoNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> producto.calcularPrecioConDescuento(-10));
    }

    @Test
    @DisplayName("Verificar si tiene stock disponible")
    void testTieneStock() {
        assertTrue(producto.tieneStock());

        Producto sinStock = new Producto("Agotado", 50.0, 0);
        assertFalse(sinStock.tieneStock());
    }

    @Test
    @DisplayName("Establecer y obtener categoría")
    void testCategoria() {
        producto.setCategoria("Electrónica");

        assertEquals("Electrónica", producto.getCategoria());
    }

    @Nested
    @DisplayName("Pruebas de operaciones múltiples")
    class OperacionesMultiplesTest {

        @Test
        @DisplayName("Varias operaciones en el mismo producto")
        void testVariasOperaciones() {
            producto.reducirStock(2);      // Stock: 8
            producto.aumentarStock(5);     // Stock: 13
            producto.setPrecio(1300.0);    // Precio: 1300
            producto.setCategoria("Tech");
            producto.desactivar();

            assertAll(
                    () -> assertEquals(13, producto.getStock()),
                    () -> assertEquals(1300.0, producto.getPrecio()),
                    () -> assertEquals("Tech", producto.getCategoria()),
                    () -> assertFalse(producto.isActivo())
            );
        }

        @Test
        @DisplayName("Calcular precio final con múltiples descuentos simulados")
        void testDescuentosAcumulados() {
            // Descuento del 20%
            double precioConDescuento1 = producto.calcularPrecioConDescuento(20);
            assertEquals(960.0, precioConDescuento1, 0.01);

            // Crear nuevo precio base y aplicar otro 10%
            producto.setPrecio(precioConDescuento1);
            double precioConDescuento2 = producto.calcularPrecioConDescuento(10);
            assertEquals(864.0, precioConDescuento2, 0.01);
        }
    }

    @Test
    @DisplayName("Verificar toString del producto")
    void testToString() {
        producto.setCategoria("Computadoras");
        String resultado = producto.toString();

        assertAll(
                () -> assertTrue(resultado.contains("Laptop Dell")),
                () -> assertTrue(resultado.contains("1200")),
                () -> assertTrue(resultado.contains("10")),
                () -> assertTrue(resultado.contains("Computadoras")),
                () -> assertTrue(resultado.contains("true"))
        );
    }

    @AfterEach
    void tearDown() {
        producto = null;
    }
}