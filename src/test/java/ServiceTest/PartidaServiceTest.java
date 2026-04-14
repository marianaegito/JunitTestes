package ServiceTest;

import model.Partida;
import model.Time;
import org.junit.jupiter.api.Test;
import service.PartidaService;

import static org.junit.jupiter.api.Assertions.*;

public class PartidaServiceTest {

    @Test
    void deveRetornarVitoriaTimeA() {

        // Criação dos times
        Time brasil = new Time("Brasil");
        Time argentina = new Time("Argentina");

        // Brasil vence nos gols
        Partida partida = new Partida(brasil, argentina,
                3, 1,
                2, 3,
                0, 1);

        PartidaService service = new PartidaService();

        String resultado = service.definirResultado(partida);

        // Verifica se Brasil venceu
        assertEquals("Brasil", resultado);
    }

    @Test
    void deveRetornarEmpate() {

        Time brasil = new Time("Brasil");
        Time argentina = new Time("Argentina");

        // Tudo igual → empate
        Partida partida = new Partida(brasil, argentina,
                1, 1,
                2, 2,
                0, 0);

        PartidaService service = new PartidaService();

        assertEquals("EMPATE", service.definirResultado(partida));
    }

    @Test
    void deveLancarExcecaoParaValoresNegativos() {

        Time brasil = new Time("Brasil");
        Time argentina = new Time("Argentina");

        // Testa regra de validação (não aceita negativos)
        assertThrows(IllegalArgumentException.class, () -> {
            new Partida(brasil, argentina,
                    -1, 2,
                    0, 0,
                    0, 0);
        });
    }

    @Test
    void deveVencerTimeComMenosCartoesVermelhos() {

        Time brasil = new Time("Brasil");
        Time argentina = new Time("Argentina");

        // Empate em gols → desempate por vermelho
        Partida partida = new Partida(brasil, argentina,
                1, 1,
                3, 3,
                0, 1);

        PartidaService service = new PartidaService();

        assertEquals("Brasil", service.definirResultado(partida));
    }

    @Test
    void deveVencerTimeComMenosCartoesAmarelos() {

        Time brasil = new Time("Brasil");
        Time argentina = new Time("Argentina");

        // Empate em gols e vermelhos → desempate por amarelo
        Partida partida = new Partida(brasil, argentina,
                1, 1,
                2, 4,
                1, 1);

        PartidaService service = new PartidaService();

        assertEquals("Brasil", service.definirResultado(partida));
    }

    @Test
    void deveManterEmpateMesmoComCartoesIguais() {

        Time brasil = new Time("Brasil");
        Time argentina = new Time("Argentina");

        // Tudo igual → continua empate
        Partida partida = new Partida(brasil, argentina,
                2, 2,
                3, 3,
                1, 1);

        PartidaService service = new PartidaService();

        assertEquals("EMPATE", service.definirResultado(partida));
    }
}