package br.com.infnet.pessoa.limites;

import br.com.infnet.model.Pessoa;
import net.jqwik.api.*;
import net.jqwik.api.constraints.DoubleRange;

public class PessoaLimitesJqwikTest {

    // -------------------------------------------------------------
    // 1. PESO VÁLIDO
    // -------------------------------------------------------------

    @Property
    boolean pesoValido_naoLancaExcecao(@ForAll @DoubleRange(min = 30.0, max = 350.0) double peso) {
        Pessoa p = new Pessoa(peso, 1.75);
        return p.getPeso() == peso;
    }

    // -------------------------------------------------------------
    // 2. PESO INVÁLIDO
    // -------------------------------------------------------------

    @Property
    boolean pesoInvalido_lancaExcecao(@ForAll double peso) {

        Assume.that(peso < 30 || peso > 350);

        try {
            new Pessoa(peso, 1.75);
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    // -------------------------------------------------------------
    // 3. ALTURA VÁLIDA (metros ou centímetros)
    // -------------------------------------------------------------

    @Property
    boolean alturaValida_naoLancaExcecao(@ForAll("alturasValidas") double altura) {
        Pessoa p = new Pessoa(70, altura);
        return p.getAltura() > 0;
    }

    @Provide
    Arbitrary<Double> alturasValidas() {
        Arbitrary<Double> metros = Arbitraries.doubles().between(1.0, 2.5);
        Arbitrary<Double> cm = Arbitraries.doubles().between(100.0, 250.0);
        return Arbitraries.oneOf(metros, cm);
    }

    // -------------------------------------------------------------
    // 4. ALTURA INVÁLIDA
    // -------------------------------------------------------------

    @Property
    boolean alturaInvalida_lancaExcecao(@ForAll double altura) {

        boolean invalida =
                !((altura >= 1.0 && altura <= 2.5) ||
                        (altura >= 100.0 && altura <= 250.0));

        Assume.that(invalida);

        try {
            new Pessoa(70, altura);
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }

    // -------------------------------------------------------------
    // 5. COMBINAÇÕES VÁLIDAS
    // -------------------------------------------------------------

    @Property
    boolean combinacaoValida_naoLancaExcecao(
            @ForAll @DoubleRange(min = 30.0, max = 350.0) double peso,
            @ForAll("alturasValidas") double altura) {

        Pessoa p = new Pessoa(peso, altura);
        return p.getPeso() == peso && p.getAltura() > 0;
    }

    // -------------------------------------------------------------
    // 6. COMBINAÇÕES INVÁLIDAS
    // -------------------------------------------------------------

    @Property
    boolean combinacaoInvalida_lancaExcecao(
            @ForAll double peso,
            @ForAll double altura) {

        boolean pesoInvalido = peso < 30 || peso > 350;
        boolean alturaInvalida =
                !((altura >= 1.0 && altura <= 2.5) ||
                        (altura >= 100 && altura <= 250));

        Assume.that(pesoInvalido || alturaInvalida);

        try {
            new Pessoa(peso, altura);
            return false;
        } catch (IllegalArgumentException e) {
            return true;
        }
    }
}

