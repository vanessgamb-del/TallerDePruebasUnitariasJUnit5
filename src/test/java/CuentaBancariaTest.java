import org.junit.jupiter.api.Test;
import org.example.CuentaBancaria;
import static org.junit.jupiter.api.Assertions.*;
public class CuentaBancariaTest {
    @Test
    void saldoAumentaAlDespositar(){
        CuentaBancaria cuenta = new CuentaBancaria(1000);
        cuenta.depositar(500);
        assertEquals(1500, cuenta.getSaldo());

    }
}
