package cuenta;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import com.example.cuenta.Cuenta;



public class CuentaTest {

        @Test
        public void verSaldo() {
        Cuenta cuenta = new Cuenta();
        cuenta.verSaldo();
        assertEquals(0.0, cuenta.verSaldo(), 0.001, "El saldo mostrado no es correcto.");
    }

}
