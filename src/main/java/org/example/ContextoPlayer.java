package org.example;

import java.util.ArrayList;
import java.util.List;

public class ContextoPlayer {
    private final List<String> historicoExecucao = new ArrayList<>();

    public void adicionarLog(String log) {
        historicoExecucao.add(log);
    }

    public List<String> getHistoricoExecucao() {
        return historicoExecucao;
    }
}