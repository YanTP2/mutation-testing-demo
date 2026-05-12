package com.exemplo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GerenciadorDeNotasTest {

    private GerenciadorDeNotas gerenciador;

    @BeforeEach
    void setUp() {
        gerenciador = new GerenciadorDeNotas();
    }

    // ========================================================
    // FASE 1 — Testes fracos (boa cobertura, poucos limites)
    // ========================================================

    @Nested
    @DisplayName("classificar() - Fase 1")
    class ClassificarFase1 {

        @Test
        @DisplayName("Nota 9.5 deve retornar A")
        void deveRetornarA() {
            assertEquals("A", gerenciador.classificar(9.5));
        }

        @Test
        @DisplayName("Nota 7.5 deve retornar B")
        void deveRetornarB() {
            assertEquals("B", gerenciador.classificar(7.5));
        }

        @Test
        @DisplayName("Nota 5.5 deve retornar C")
        void deveRetornarC() {
            assertEquals("C", gerenciador.classificar(5.5));
        }

        @Test
        @DisplayName("Nota 3.0 deve retornar D")
        void deveRetornarD() {
            assertEquals("D", gerenciador.classificar(3.0));
        }

        @Test
        @DisplayName("Nota negativa deve lançar exceção")
        void deveLancarExcecaoParaNotaNegativa() {
            assertThrows(IllegalArgumentException.class, () -> gerenciador.classificar(-1));
        }
    }

    @Nested
    @DisplayName("calcularMediaPonderada() - Fase 1")
    class MediaPonderadaFase1 {

        @Test
        @DisplayName("Deve calcular média ponderada corretamente")
        void deveCalcularMedia() {
            List<Double> notas = Arrays.asList(8.0, 6.0);
            List<Double> pesos = Arrays.asList(2.0, 1.0);
            assertEquals(7.333, gerenciador.calcularMediaPonderada(notas, pesos), 0.001);
        }

        @Test
        @DisplayName("Listas nulas devem lançar exceção")
        void deveLancarExcecaoParaListasNulas() {
            assertThrows(IllegalArgumentException.class,
                    () -> gerenciador.calcularMediaPonderada(null, null));
        }
    }

    @Nested
    @DisplayName("verificarAprovacao() - Fase 1")
    class VerificarAprovacaoFase1 {

        @Test
        @DisplayName("Aluno com média 7.0 e frequência 80% deve ser aprovado")
        void deveAprovar() {
            assertTrue(gerenciador.verificarAprovacao(7.0, 80.0));
        }

        @Test
        @DisplayName("Aluno com média 3.0 e frequência 80% deve ser reprovado")
        void deveReprovar() {
            assertFalse(gerenciador.verificarAprovacao(3.0, 80.0));
        }
    }

    @Nested
    @DisplayName("contarAprovados() - Fase 1")
    class ContarAprovadosFase1 {

        @Test
        @DisplayName("Deve contar 2 aprovados em 3 alunos")
        void deveContarAprovados() {
            List<Double> medias = Arrays.asList(8.0, 3.0, 6.0);
            List<Double> frequencias = Arrays.asList(90.0, 80.0, 80.0);
            assertEquals(2, gerenciador.contarAprovados(medias, frequencias));
        }
    }

    @Nested
    @DisplayName("calcularPercentualAprovacao() - Fase 1")
    class PercentualAprovacaoFase1 {

        @Test
        @DisplayName("Deve calcular 75% de aprovação")
        void deveCalcularPercentual() {
            List<Double> medias = Arrays.asList(8.0, 3.0, 6.0, 9.0);
            List<Double> frequencias = Arrays.asList(90.0, 80.0, 80.0, 95.0);
            assertEquals(75.0, gerenciador.calcularPercentualAprovacao(medias, frequencias), 0.01);
        }
    }

    @Nested
    @DisplayName("turmaAtingiuMeta() - Fase 1")
    class TurmaMetaFase1 {

        @Test
        @DisplayName("Turma com boa aprovação deve atingir meta")
        void deveAtingirMeta() {
            List<Double> medias = Arrays.asList(8.0, 7.0, 6.0, 9.0);
            List<Double> frequencias = Arrays.asList(90.0, 80.0, 80.0, 95.0);
            assertTrue(gerenciador.turmaAtingiuMeta(medias, frequencias));
        }
    }
}
