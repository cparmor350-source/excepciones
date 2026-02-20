import model.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EntradaTest {

    @Test
    void precioGradaCorrecto() {
        Concierto c = new Concierto("Test", true, 10, 100);
        Entradas e = new Entradas(c, Entradas.Tipo.GRADA);
        assertEquals(100, e.getPrecioTotal());
    }

    @Test
    void precioVipCorrecto() {
        Concierto c = new Concierto("Test", true, 10, 100);
        Entradas e = new Entradas(c, Entradas.Tipo.VIP);
        assertEquals(150, e.getPrecioTotal());
    }
}