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

    // ========================================================
    // FASE 2 — Testes fortes (valores limite para matar mutantes)
    // ========================================================

    @Nested
    @DisplayName("classificar() - Fase 2 (limites)")
    class ClassificarFase2 {

        @Test
        @DisplayName("Nota 9.0 (limite) deve retornar A")
        void limiteInferiorA() {
            assertEquals("A", gerenciador.classificar(9.0));
        }

        @Test
        @DisplayName("Nota 7.0 (limite) deve retornar B")
        void limiteInferiorB() {
            assertEquals("B", gerenciador.classificar(7.0));
        }

        @Test
        @DisplayName("Nota 5.0 (limite) deve retornar C")
        void limiteInferiorC() {
            assertEquals("C", gerenciador.classificar(5.0));
        }

        @Test
        @DisplayName("Nota 4.9 deve retornar D")
        void logoAbaixoDeC() {
            assertEquals("D", gerenciador.classificar(4.9));
        }

        @Test
        @DisplayName("Nota 8.9 deve retornar B")
        void logoAbaixoDeA() {
            assertEquals("B", gerenciador.classificar(8.9));
        }

        @Test
        @DisplayName("Nota 6.9 deve retornar C")
        void logoAbaixoDeB() {
            assertEquals("C", gerenciador.classificar(6.9));
        }

        @Test
        @DisplayName("Nota 0 (limite inferior válido) deve retornar D")
        void limiteInferiorValido() {
            assertEquals("D", gerenciador.classificar(0));
        }

        @Test
        @DisplayName("Nota 10.0 (limite superior válido) deve retornar A")
        void limiteSuperiorValido() {
            assertEquals("A", gerenciador.classificar(10.0));
        }

        @Test
        @DisplayName("Nota 10.1 deve lançar exceção")
        void deveLancarExcecaoParaNotaAcimaDe10() {
            assertThrows(IllegalArgumentException.class, () -> gerenciador.classificar(10.1));
        }
    }

    @Nested
    @DisplayName("calcularMediaPonderada() - Fase 2")
    class MediaPonderadaFase2 {

        @Test
        @DisplayName("Listas vazias devem lançar exceção")
        void deveLancarExcecaoParaListasVazias() {
            assertThrows(IllegalArgumentException.class,
                    () -> gerenciador.calcularMediaPonderada(Collections.emptyList(), Collections.emptyList()));
        }

        @Test
        @DisplayName("Listas de tamanhos diferentes devem lançar exceção")
        void deveLancarExcecaoParaTamanhosDiferentes() {
            assertThrows(IllegalArgumentException.class,
                    () -> gerenciador.calcularMediaPonderada(Arrays.asList(8.0, 6.0), Arrays.asList(2.0)));
        }

        @Test
        @DisplayName("Uma única nota deve retornar ela mesma")
        void deveRetornarNotaUnica() {
            assertEquals(7.0, gerenciador.calcularMediaPonderada(
                    Arrays.asList(7.0), Arrays.asList(1.0)), 0.001);
        }
    }

    @Nested
    @DisplayName("verificarAprovacao() - Fase 2 (limites)")
    class VerificarAprovacaoFase2 {

        @Test
        @DisplayName("Média 7.0 e frequência 60.0 → reprovado por frequência")
        void reprovarPorFrequencia() {
            assertFalse(gerenciador.verificarAprovacao(7.0, 60.0));
        }

        @Test
        @DisplayName("Média 5.0 e frequência 75.0 → aprovado (limites exatos)")
        void aprovarNoLimiteExato() {
            assertTrue(gerenciador.verificarAprovacao(5.0, 75.0));
        }

        @Test
        @DisplayName("Média 4.9 e frequência 80.0 → reprovado (logo abaixo do limite)")
        void reprovarLogoAbaixoDoLimiteMedia() {
            assertFalse(gerenciador.verificarAprovacao(4.9, 80.0));
        }

        @Test
        @DisplayName("Média 7.0 e frequência 74.9 → reprovado (logo abaixo do limite)")
        void reprovarLogoAbaixoDoLimiteFrequencia() {
            assertFalse(gerenciador.verificarAprovacao(7.0, 74.9));
        }

        @Test
        @DisplayName("Média 0 e frequência 80 → reprovado (media válida)")
        void mediaZeroValida() {
            assertFalse(gerenciador.verificarAprovacao(0, 80));
        }

        @Test
        @DisplayName("Média 10 e frequência 80 → aprovado (media válida)")
        void mediaDezValida() {
            assertTrue(gerenciador.verificarAprovacao(10, 80));
        }

        @Test
        @DisplayName("Média 7 e frequência 0 → reprovado (freq válida)")
        void frequenciaZeroValida() {
            assertFalse(gerenciador.verificarAprovacao(7, 0));
        }

        @Test
        @DisplayName("Média 7 e frequência 100 → aprovado (freq válida)")
        void frequenciaCemValida() {
            assertTrue(gerenciador.verificarAprovacao(7, 100));
        }

        @Test
        @DisplayName("Média -1 deve lançar exceção")
        void excecaoMediaNegativa() {
            assertThrows(IllegalArgumentException.class, () -> gerenciador.verificarAprovacao(-1, 80));
        }

        @Test
        @DisplayName("Média 11 deve lançar exceção")
        void excecaoMediaAcimaDe10() {
            assertThrows(IllegalArgumentException.class, () -> gerenciador.verificarAprovacao(11, 80));
        }

        @Test
        @DisplayName("Frequência -1 deve lançar exceção")
        void excecaoFrequenciaNegativa() {
            assertThrows(IllegalArgumentException.class, () -> gerenciador.verificarAprovacao(7, -1));
        }

        @Test
        @DisplayName("Frequência 101 deve lançar exceção")
        void excecaoFrequenciaAcimaDe100() {
            assertThrows(IllegalArgumentException.class, () -> gerenciador.verificarAprovacao(7, 101));
        }
    }

    @Nested
    @DisplayName("contarAprovados() - Fase 2")
    class ContarAprovadosFase2 {

        @Test
        @DisplayName("Nenhum aprovado")
        void nenhumAprovado() {
            List<Double> medias = Arrays.asList(3.0, 2.0);
            List<Double> frequencias = Arrays.asList(90.0, 80.0);
            assertEquals(0, gerenciador.contarAprovados(medias, frequencias));
        }

        @Test
        @DisplayName("Listas nulas devem lançar exceção")
        void deveLancarExcecaoParaListasNulas() {
            assertThrows(IllegalArgumentException.class,
                    () -> gerenciador.contarAprovados(null, null));
        }
    }

    @Nested
    @DisplayName("calcularPercentualAprovacao() - Fase 2")
    class PercentualAprovacaoFase2 {

        @Test
        @DisplayName("Listas vazias devem retornar 0.0")
        void listaVaziaRetornaZero() {
            assertEquals(0.0, gerenciador.calcularPercentualAprovacao(
                    Collections.emptyList(), Collections.emptyList()), 0.01);
        }

        @Test
        @DisplayName("Todos aprovados deve retornar 100%")
        void todosAprovados() {
            List<Double> medias = Arrays.asList(8.0, 7.0, 9.0);
            List<Double> frequencias = Arrays.asList(90.0, 80.0, 95.0);
            assertEquals(100.0, gerenciador.calcularPercentualAprovacao(medias, frequencias), 0.01);
        }
    }

    @Nested
    @DisplayName("turmaAtingiuMeta() - Fase 2")
    class TurmaMetaFase2 {

        @Test
        @DisplayName("Turma com baixa aprovação não deve atingir meta")
        void naoDeveAtingirMeta() {
            List<Double> medias = Arrays.asList(3.0, 2.0, 8.0);
            List<Double> frequencias = Arrays.asList(90.0, 80.0, 90.0);
            assertFalse(gerenciador.turmaAtingiuMeta(medias, frequencias));
        }

        @Test
        @DisplayName("Turma com exatamente 70% de aprovação deve atingir meta")
        void deveAtingirMetaNoLimite() {
            List<Double> medias = Arrays.asList(8.0, 7.0, 6.0, 9.0, 8.0, 7.0, 6.0, 3.0, 2.0, 1.0);
            List<Double> frequencias = Arrays.asList(90.0, 80.0, 80.0, 95.0, 85.0, 90.0, 75.0, 90.0, 80.0, 80.0);
            assertTrue(gerenciador.turmaAtingiuMeta(medias, frequencias));
        }
    }
}
