package br.com.infnet.pessoa.particoes;

import br.com.infnet.model.Pessoa;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PessoaParticoesTest {

    // -------------------------------------------------------------
    // 1. PARTIÇÕES — PESO
    // -------------------------------------------------------------
    @Test
    @DisplayName("Peso inválido — partição inferior (< 30) deve lançar exceção")
    void pesoInvalidoInferior() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(10, 1.75));
    }

    @Test
    @DisplayName("Peso válido — partição válida (31 até 350)")
    void pesoValido() {
        Pessoa p1 = new Pessoa(31, 1.75);
        Pessoa p2 = new Pessoa(150, 1.80);
        Pessoa p3 = new Pessoa(350, 1.60);

        assertEquals(31, p1.getPeso());
        assertEquals(150, p2.getPeso());
        assertEquals(350, p3.getPeso());
    }

    @Test
    @DisplayName("Peso inválido — partição superior (> 350)")
    void pesoInvalidoSuperior() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(390, 1.75));
    }


    // -------------------------------------------------------------
    // 2. PARTIÇÕES — ALTURA
    // -------------------------------------------------------------
    @Test
    @DisplayName("Altura inválida — partição inferior (< 1m ou < 100cm)")
    void alturaInvalidaInferior() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(60, 0.5));

        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(60, 80)); // 80cm = 0.8m
    }

    @Test
    @DisplayName("Altura válida — partição válida (1m a 2.5m ou 100cm a 250cm)")
    void alturaValida() {
        Pessoa p1 = new Pessoa(60, 1.0);
        Pessoa p2 = new Pessoa(60, 1.75);
        Pessoa p3 = new Pessoa(60, 2.5);
        Pessoa p4 = new Pessoa(60, 150);

        assertEquals(1.0, p1.getAltura());
        assertEquals(1.75, p2.getAltura());
        assertEquals(2.5, p3.getAltura());
        assertEquals(1.5, p4.getAltura());
    }

    @Test
    @DisplayName("Altura inválida — partição superior (> 2.5m ou > 250cm)")
    void alturaInvalidaSuperior() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(60, 2.51));

        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(60, 300));
    }


    // -------------------------------------------------------------
    // 3. PARTIÇÕES — COMBINAÇÕES PESO × ALTURA
    // -------------------------------------------------------------
    @Test
    @DisplayName("Partição válida — peso válido + altura válida")
    void combinacaoValida() {
        Pessoa pessoa = new Pessoa(80, 1.80);
        assertEquals(80, pessoa.getPeso());
        assertEquals(1.80, pessoa.getAltura());
    }

    @Test
    @DisplayName("Peso inválido + altura válida → deve falhar")
    void combinacaoPesoInvalidoAlturaValida() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(20, 1.80));
    }

    @Test
    @DisplayName("Peso válido + altura inválida → deve falhar")
    void combinacaoPesoValidoAlturaInvalida() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(80, 0.5));
    }

    @Test
    @DisplayName("Peso inválido + altura inválida → deve falhar (peso avaliado primeiro)")
    void combinacaoAmbosInvalidos() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(10, 0.5)); // quebra no peso
    }
}


