package org.example;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class InterpreterTest {

    @Test
    void deveInterpretarExpressaoMusicaSimples() {
        ContextoPlayer contexto = new ContextoPlayer();
        Expressao musica = new ExpressaoMusica("Numb");

        musica.interpretar(contexto);

        List<String> logs = contexto.getHistoricoExecucao();
        assertEquals(1, logs.size());
        assertEquals("Tocando: Numb", logs.get(0));
    }

    @Test
    void deveInterpretarExpressaoRepeatComMusica() {
        ContextoPlayer contexto = new ContextoPlayer();
        Expressao musica = new ExpressaoMusica("In the End");
        Expressao repeat = new ExpressaoRepeat(musica, 3);

        repeat.interpretar(contexto);

        List<String> logs = contexto.getHistoricoExecucao();
        assertEquals(3, logs.size());
        assertEquals("Tocando: In the End", logs.get(0));
        assertEquals("Tocando: In the End", logs.get(1));
        assertEquals("Tocando: In the End", logs.get(2));
    }
}