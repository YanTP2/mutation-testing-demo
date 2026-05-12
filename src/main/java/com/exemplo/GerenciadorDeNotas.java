package com.exemplo;

import java.util.List;

public class GerenciadorDeNotas {

    public String classificar(double nota) {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException("Nota deve estar entre 0 e 10");
        }
        if (nota >= 9) {
            return "A";
        }
        if (nota >= 7) {
            return "B";
        }
        if (nota >= 5) {
            return "C";
        }
        return "D";
    }

    public double calcularMediaPonderada(List<Double> notas, List<Double> pesos) {
        if (notas == null || pesos == null) {
            throw new IllegalArgumentException("Listas não podem ser nulas");
        }
        if (notas.isEmpty() || pesos.isEmpty()) {
            throw new IllegalArgumentException("Listas não podem ser vazias");
        }
        if (notas.size() != pesos.size()) {
            throw new IllegalArgumentException("Listas devem ter o mesmo tamanho");
        }

        double somaPonderada = 0;
        double somaPesos = 0;
        for (int i = 0; i < notas.size(); i++) {
            somaPonderada += notas.get(i) * pesos.get(i);
            somaPesos += pesos.get(i);
        }
        return somaPonderada / somaPesos;
    }

    public boolean verificarAprovacao(double media, double frequencia) {
        if (media < 0 || media > 10) {
            throw new IllegalArgumentException("Média deve estar entre 0 e 10");
        }
        if (frequencia < 0 || frequencia > 100) {
            throw new IllegalArgumentException("Frequência deve estar entre 0 e 100");
        }
        return media >= 5.0 && frequencia >= 75.0;
    }

    public int contarAprovados(List<Double> medias, List<Double> frequencias) {
        if (medias == null || frequencias == null) {
            throw new IllegalArgumentException("Listas não podem ser nulas");
        }
        if (medias.size() != frequencias.size()) {
            throw new IllegalArgumentException("Listas devem ter o mesmo tamanho");
        }

        int aprovados = 0;
        for (int i = 0; i < medias.size(); i++) {
            if (verificarAprovacao(medias.get(i), frequencias.get(i))) {
                aprovados++;
            }
        }
        return aprovados;
    }

    public double calcularPercentualAprovacao(List<Double> medias, List<Double> frequencias) {
        if (medias == null || frequencias == null) {
            throw new IllegalArgumentException("Listas não podem ser nulas");
        }
        if (medias.isEmpty()) {
            return 0.0;
        }
        int aprovados = contarAprovados(medias, frequencias);
        return ((double) aprovados / medias.size()) * 100;
    }

    public boolean turmaAtingiuMeta(List<Double> medias, List<Double> frequencias) {
        double percentual = calcularPercentualAprovacao(medias, frequencias);
        return percentual >= 70.0;
    }
}
