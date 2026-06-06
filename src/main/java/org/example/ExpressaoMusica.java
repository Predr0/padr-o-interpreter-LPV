package org.example;

public class ExpressaoMusica implements Expressao {
    private final String nome;

    public ExpressaoMusica(String nome) {
        this.nome = nome;
    }

    @Override
    public void interpretar(ContextoPlayer contexto) {
        contexto.adicionarLog("Tocando: " + nome);
    }
}