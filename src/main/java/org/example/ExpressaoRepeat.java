package org.example;

public class ExpressaoRepeat implements Expressao {
    private final Expressao expressao;
    private final int vezes;

    public ExpressaoRepeat(Expressao expressao, int vezes) {
        this.expressao = expressao;
        this.vezes = vezes;
    }

    @Override
    public void interpretar(ContextoPlayer contexto) {
        for (int i = 0; i < vezes; i++) {
            expressao.interpretar(contexto);
        }
    }
}