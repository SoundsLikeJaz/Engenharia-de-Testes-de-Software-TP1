package br.com.infnet.pessoa.limites;

import br.com.infnet.model.Pessoa;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PessoaLimitesTest {
    // -------------------------------------------------------------
    // 1. LIMITES — PESO
    // -------------------------------------------------------------
    @Test
    @DisplayName("Peso limite inferior (29) deve lançar exceção")
    void pesoLimiteInferior() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(29, 1.75));
    }

    @Test
    @DisplayName("Peso limite mínimo (30) não deve lançar exceção")
    void pesoLimiteMinimo() {
        Pessoa pessoa = new Pessoa(30, 1.75);
        assertEquals(30, pessoa.getPeso());
    }

    @Test
    @DisplayName("Peso limite máximo (350) não deve lançar exceção")
    void pesoLimiteMaximo() {
        Pessoa pessoa = new Pessoa(350, 1.75);
        assertEquals(350, pessoa.getPeso());
    }

    @Test
    @DisplayName("Peso limite superior (351) deve lançar exceção")
    void pesoLimiteSuperior() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(351, 1.75));
    }

    // -------------------------------------------------------------
    // 2. LIMITES — ALTURA
    // -------------------------------------------------------------

    @Test
    @DisplayName("Altura limite inferior (0.99m ou 99cm) deve lançar exceção")
    void alturaLimiteInferior() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(50, 0.99));

        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(50, 99));
    }

    @Test
    @DisplayName("Altura limite mínimo (1.0m ou 100cm) não deve lançar exceção")
    void alturaLimiteMinimo() {
        Pessoa pessoaMetros = new Pessoa(50, 1);
        Pessoa pessoaCentimetros = new Pessoa(50, 100);

        assertEquals(1, pessoaCentimetros.getAltura(), pessoaMetros.getAltura());
    }

    @Test
    @DisplayName("Altura limite máximo (2.5m ou 250cm) não deve lançar exceção")
    void alturaLimiteMaximo() {
        Pessoa pessoaMetros = new Pessoa(50, 2.5);
        Pessoa pessoaCentimetros = new Pessoa(50, 250);

        assertEquals(2.5, pessoaCentimetros.getAltura(), pessoaMetros.getAltura());
    }

    @Test
    @DisplayName("Altura limite superior (2.51m ou 251cm) deve lançar exceção")
    void alturaLimiteSuperior() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(50, 2.51));

        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(50, 251));
    }

    // -------------------------------------------------------------
    // 3. LIMITES — COMBINAÇÃO PESO + ALTURA
    // -------------------------------------------------------------
    @Test
    @DisplayName("Peso mínimo (30) + altura mínima (1.0) deve ser válido")
    void combinacaoMinimos() {
        Pessoa pessoa = new Pessoa(30, 1.0);
        assertEquals(30, pessoa.getPeso());
        assertEquals(1.0, pessoa.getAltura());
    }

    @Test
    @DisplayName("Peso mínimo (30) + altura máxima (2.5) deve ser válido")
    void combinacaoPesoMinimoAlturaMaxima() {
        Pessoa pessoa = new Pessoa(30, 2.5);
        assertEquals(30, pessoa.getPeso());
        assertEquals(2.5, pessoa.getAltura());
    }

    @Test
    @DisplayName("Peso máximo (350) + altura mínima (1.0) deve ser válido")
    void combinacaoPesoMaximoAlturaMinima() {
        Pessoa pessoa = new Pessoa(350, 1.0);
        assertEquals(350, pessoa.getPeso());
        assertEquals(1.0, pessoa.getAltura());
    }

    @Test
    @DisplayName("Peso máximo (350) + altura máxima (2.5) deve ser válido")
    void combinacaoMaximos() {
        Pessoa pessoa = new Pessoa(350, 2.5);
        assertEquals(350, pessoa.getPeso());
        assertEquals(2.5, pessoa.getAltura());
    }

// ---------------------- COMBINAÇÕES INVÁLIDAS ----------------------

    @Test
    @DisplayName("Peso limite inferior (29) + altura mínima (1.0) deve lançar exceção")
    void combinacaoPesoInferiorAlturaMinima() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(29, 1.0));
    }

    @Test
    @DisplayName("Peso mínimo (30) + altura inferior (0.99) deve lançar exceção")
    void combinacaoPesoMinimoAlturaInferior() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(30, 0.99));
    }

    @Test
    @DisplayName("Peso limite superior (351) + altura máxima (2.5) deve lançar exceção")
    void combinacaoPesoSuperiorAlturaMaxima() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(351, 2.5));
    }

    @Test
    @DisplayName("Peso máximo (350) + altura superior (2.51) deve lançar exceção")
    void combinacaoPesoMaximoAlturaSuperior() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(350, 2.51));
    }

    @Test
    @DisplayName("Peso inferior (29) + altura inferior (0.99) deve lançar exceção (peso falha primeiro)")
    void combinacaoAmbosInferiores() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(29, 0.99));
    }

    @Test
    @DisplayName("Peso superior (351) + altura superior (2.51) deve lançar exceção (peso falha primeiro)")
    void combinacaoAmbosSuperiores() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(351, 2.51));
    }
}
