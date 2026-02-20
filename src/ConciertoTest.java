import model.*;
import exceptions.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ConciertoTest {

    @Test
    void precioMedioCorrecto() throws Exception {
        Concierto c = new Concierto("Test", true, 10, 100);
        c.venderEntrada(new Entradas(c, Entradas.Tipo.GRADA));
        c.venderEntrada(new Entradas(c, Entradas.Tipo.VIP));

        assertEquals(125, c.calcularPrecioMedio());
    }

    @Test
    void lanzaExcepcionSinEntradas() {
        Concierto c = new Concierto("Test", true, 10, 100);
        assertThrows(CeroEntradasExceptions.class, c::calcularPrecioMedio);
    }
}