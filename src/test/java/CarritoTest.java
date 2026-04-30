
import org.example.Carrito;
import org.example.Producto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CarritoTest {

    @Test
    void unCarritoRecienCreadoEstaVacio() {
        Carrito carrito = new Carrito();
        boolean resultado = carrito.estaVacio();
        assertTrue(resultado);
    }

    @Test
    void despuesDeAgregarUnProductoLaCantidadEsUno() {

        Carrito carrito = new Carrito();
        Producto producto = new Producto("Camiseta", 25.0, 10);
        carrito.agregar(producto);
        assertEquals(1, carrito.cantidadDeProductos());
    }

    @Test
    void elTotalDeUnCarritoConDosProductosEsLaSumaDeSusPrecios() {
        Carrito carrito = new Carrito();
        Producto p1 = new Producto("Zapatos", 50.0, 5);
        Producto p2 = new Producto("Gorra", 20.0, 5);
        double totalEsperado = 70.0;

        carrito.agregar(p1);
        carrito.agregar(p2);
        assertEquals(totalEsperado, carrito.calcularTotal());
    }

    @Test
    void unCarritoConAlMenosUnProductoNoEstaVacio() {
        Carrito carrito = new Carrito();
        Producto p1 = new Producto("Pantalón", 40.0, 2);
        carrito.agregar(p1);
        assertFalse(carrito.estaVacio());
    }

    @Test
    void elTotalDeUnCarritoVacioEsCero() {
        Carrito carrito = new Carrito();
        double total = carrito.calcularTotal();
        assertEquals(0, total);
    }
}