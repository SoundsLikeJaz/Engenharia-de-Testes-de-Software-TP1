package br.com.infnet.pessoa.particoes;

import br.com.infnet.model.Pessoa;
import net.jqwik.api.*;
import net.jqwik.api.constraints.DoubleRange;
import net.jqwik.api.constraints.IntRange;

import static org.junit.jupiter.api.Assertions.*;

public class PessoaParticoesJqwikTest {

    // -------------------------------------------------------------
    // 1. PARTIÇÕES — PESO
    // -------------------------------------------------------------

    @Property
    boolean pesoInvalidoInferior(
            @ForAll @IntRange(min = Integer.MIN_VALUE, max = 29) int pesoInvalido,
            @ForAll @DoubleRange(min = 1.0, max = 2.5) double alturaValida
    ) {
        return assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(pesoInvalido, alturaValida)) != null;
    }

    @Property
    boolean pesoValido(
            @ForAll @IntRange(min = 30, max = 350) int pesoValido,
            @ForAll @DoubleRange(min = 1.0, max = 2.5) double alturaValida
    ) {
        Pessoa p = new Pessoa(pesoValido, alturaValida);
        return p.getPeso() == pesoValido;
    }

    @Property
    boolean pesoInvalidoSuperior(
            @ForAll @IntRange(min = 351, max = Integer.MAX_VALUE) int pesoInvalido,
            @ForAll @DoubleRange(min = 1.0, max = 2.5) double alturaValida
    ) {
        return assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(pesoInvalido, alturaValida)) != null;
    }


    // -------------------------------------------------------------
    // 2. PARTIÇÕES — ALTURA
    // -------------------------------------------------------------

    @Property
    boolean alturaInvalidaInferior(
            @ForAll @DoubleRange(min = -1000.0, max = 0.99) double alturaInvalida,
            @ForAll @IntRange(min = 30, max = 350) int pesoValido
    ) {
        return assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(pesoValido, alturaInvalida)) != null;
    }

    @Property
    boolean alturaValida(
            @ForAll("alturasValidas") double alturaValida,
            @ForAll @IntRange(min = 30, max = 350) int pesoValido
    ) {
        Pessoa p = new Pessoa(pesoValido, alturaValida);

        return p.getAltura() == (alturaValida > 10 ? alturaValida / 100 : alturaValida);
    }

    @Provide
    Arbitrary<Double> alturasValidas() {
        return Arbitraries.oneOf(
                Arbitraries.doubles().between(1.0, 2.5),     // formato em metros
                Arbitraries.doubles().between(100, 250)      // formato em centímetros
        );
    }

    // 1) Alturas em metros inválidas: 2.51m .. 3.0m (não são convertidas -> devem lançar)
    @Property
    boolean alturaInvalidaSuperiorEmMetros(
            @ForAll @DoubleRange(min = 2.51, max = 3.0) double alturaInvalida,
            @ForAll @IntRange(min = 30, max = 350) int pesoValido
    ) {
        return org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(pesoValido, alturaInvalida)) != null;
    }

    // 2) Alturas em centímetros inválidas: > 250 cm (por exemplo 251 .. 10000 -> após dividir -> >2.5 -> devem lançar)
    @Property
    boolean alturaInvalidaSuperiorEmCentimetros(
            @ForAll @DoubleRange(min = 251.0, max = 10000.0) double alturaInvalidaCm,
            @ForAll @IntRange(min = 30, max = 350) int pesoValido
    ) {
        // aqui o gerador dá valores em "cm"; o código vai dividir por 100 e então a altura resultante será > 2.5
        return org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(pesoValido, alturaInvalidaCm)) != null;
    }



    // -------------------------------------------------------------
    // 3. PARTIÇÕES — COMBINAÇÕES PESO × ALTURA
    // -------------------------------------------------------------

    @Property
    boolean combinacaoValida(
            @ForAll @IntRange(min = 30, max = 350) int pesoValido,
            @ForAll("alturasValidas") double alturaValida
    ) {
        Pessoa p = new Pessoa(pesoValido, alturaValida);
        double alturaEsperada = (alturaValida > 10 ? alturaValida / 100 : alturaValida);

        return p.getPeso() == pesoValido &&
                p.getAltura() == alturaEsperada;
    }

    @Property
    boolean combinacaoPesoInvalidoAlturaValida(
            @ForAll @IntRange(min = Integer.MIN_VALUE, max = 29) int pesoInvalido,
            @ForAll("alturasValidas") double alturaValida
    ) {
        return assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(pesoInvalido, alturaValida)) != null;
    }

    @Property
    boolean combinacaoPesoValidoAlturaInvalida(
            @ForAll @IntRange(min = 30, max = 350) int pesoValido,
            @ForAll @DoubleRange(min = -1000, max = 0.99) double alturaInvalida
    ) {
        return assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(pesoValido, alturaInvalida)) != null;
    }

    @Property
    boolean combinacaoAmbosInvalidos(
            @ForAll @IntRange(min = Integer.MIN_VALUE, max = 29) int pesoInvalido,
            @ForAll @DoubleRange(min = -1000, max = 0.99) double alturaInvalida
    ) {
        // Peso é avaliado primeiro → exceção esperada
        return assertThrows(IllegalArgumentException.class,
                () -> new Pessoa(pesoInvalido, alturaInvalida)) != null;
    }
}

