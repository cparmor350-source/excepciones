import model.*;
import exceptions.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UsuarioTest {

    @Test
    void valorarCorrectamente() throws Exception {
        Concierto c = new Concierto("Test", true, 10, 100);
        Usuario u = new Usuario("Carlos");

        u.comprarEntrada(c, Entradas.Tipo.GRADA);
        u.valorar(c, 8);

        assertEquals(8, u.getValoraciones().get(c));
    }

    @Test
    void lanzaExcepcionNoAsistido() {
        Concierto c = new Concierto("Test", true, 10, 100);
        Usuario u = new Usuario("Carlos");

        assertThrows(ConciertoNoAsistidoException.class, () -> u.valorar(c, 7));
    }
}