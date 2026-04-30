import org.example.Producto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductoTest {

    @Test
    void elPrecioDebeSerElDelConstructor() {

        double precioEsperado = 2700.0;
        Producto producto = new Producto("Laptop", precioEsperado, 10);
        double precioObtenido = producto.getPrecio();
        assertEquals(precioEsperado, precioObtenido);
    }

    @Test
    void productoConStockMayorAZeroEstaDisponible() {
        Producto producto = new Producto("Mouse", 20.0, 5);
        boolean disponible = producto.estaDisponible();
        assertTrue(disponible);
    }

    @Test
    void productoConStockCeroNoEstaDisponible() {
        Producto producto = new Producto("Teclado", 50.0, 0);
        boolean disponible = producto.estaDisponible();
        assertFalse(disponible);
    }

    @Test
    void reducirStockDisminuyeCorrectamente() {

        Producto producto = new Producto("Monitor", 300.0, 10);
        int cantidadAReducir = 3;
        int stockEsperado = 7;

        producto.reducirStock(cantidadAReducir);
        assertEquals(stockEsperado, producto.getStock());
    }

    @Test
    void intentarReducirMasDeLoDisponibleLanzaExcepcion() {

        Producto producto = new Producto("Cable HDMI", 15.0, 2);
        assertThrows(IllegalArgumentException.class, () -> {
            producto.reducirStock(5);
        });
    }

    @Test
    void crearProductoConPrecioNegativoLanzaExcepcion() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Producto("Invalido", -10.0, 5);
        });
    }
}
