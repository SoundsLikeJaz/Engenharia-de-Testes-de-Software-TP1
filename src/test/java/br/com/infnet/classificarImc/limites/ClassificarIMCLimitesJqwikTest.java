package br.com.infnet.classificarImc.limites;

import br.com.infnet.util.ClassificarIMC;
import net.jqwik.api.*;
import net.jqwik.api.constraints.DoubleRange;

import static org.junit.jupiter.api.Assertions.*;

public class ClassificarIMCLimitesJqwikTest {

    // -------------------------------------------------------------
    // 1. MAGREZA GRAVE — (0 até <16.0)
    // -------------------------------------------------------------
    @Property
    boolean magrezaGraveIntervalo(
            @ForAll @DoubleRange(min = 0, max = 15.9) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Magreza grave");
    }

    @Property
    boolean magrezaGraveLimiteSuperior() {
        return ClassificarIMC.classificar(15.999).equals("Magreza grave");
    }

    @Property
    boolean magrezaGraveLimiteTransicao() {
        return ClassificarIMC.classificar(16.0).equals("Magreza moderada");
    }


    // -------------------------------------------------------------
    // 2. MAGREZA MODERADA — [16.0 até <17.0)
    // -------------------------------------------------------------
    @Property
    boolean magrezaModeradaIntervalo(
            @ForAll @DoubleRange(min = 16.0, max = 16.9) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Magreza moderada");
    }

    @Property
    boolean magrezaModeradaLimiteTransicao() {
        return ClassificarIMC.classificar(17.0).equals("Magreza leve");
    }


    // -------------------------------------------------------------
    // 3. MAGREZA LEVE — [17.0 até <18.5)
    // -------------------------------------------------------------
    @Property
    boolean magrezaLeveIntervalo(
            @ForAll @DoubleRange(min = 17.0, max = 18.4) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Magreza leve");
    }

    @Property
    boolean magrezaLeveLimiteTransicao() {
        return ClassificarIMC.classificar(18.5).equals("Saudável");
    }


    // -------------------------------------------------------------
    // 4. SAUDÁVEL — [18.5 até <25.0)
    // -------------------------------------------------------------
    @Property
    boolean saudavelIntervalo(
            @ForAll @DoubleRange(min = 18.5, max = 24.9) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Saudável");
    }

    @Property
    boolean saudavelLimiteTransicao() {
        return ClassificarIMC.classificar(25.0).equals("Sobrepeso");
    }


    // -------------------------------------------------------------
    // 5. SOBREPESO — [25.0 até <30.0)
    // -------------------------------------------------------------
    @Property
    boolean sobrepesoIntervalo(
            @ForAll @DoubleRange(min = 25.0, max = 29.9) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Sobrepeso");
    }

    @Property
    boolean sobrepesoLimiteTransicao() {
        return ClassificarIMC.classificar(30.0).equals("Obesidade Grau I");
    }


    // -------------------------------------------------------------
    // 6. OBESIDADE GRAU I — [30.0 até <35.0)
    // -------------------------------------------------------------
    @Property
    boolean obesidadeGIIntervalo(
            @ForAll @DoubleRange(min = 30.0, max = 34.9) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Obesidade Grau I");
    }

    @Property
    boolean obesidadeGILimiteTransicao() {
        return ClassificarIMC.classificar(35.0).equals("Obesidade Grau II");
    }


    // -------------------------------------------------------------
    // 7. OBESIDADE GRAU II — [35.0 até <40.0)
    // -------------------------------------------------------------
    @Property
    boolean obesidadeGIIIntervalo(
            @ForAll @DoubleRange(min = 35.0, max = 39.9) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Obesidade Grau II");
    }

    @Property
    boolean obesidadeGIILimiteTransicao() {
        return ClassificarIMC.classificar(40.0).equals("Obesidade Grau III");
    }


    // -------------------------------------------------------------
    // 8. OBESIDADE GRAU III — [40.0 até infinito)
    // -------------------------------------------------------------
    @Property
    boolean obesidadeGIIIIntervalo(
            @ForAll @DoubleRange(min = 40.0, max = 10000.0) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Obesidade Grau III");
    }


    // -------------------------------------------------------------
    // 9. VALOR NEGATIVO — exceção
    // -------------------------------------------------------------
    @Property
    boolean imcNegativo(
            @ForAll @DoubleRange(min = -10000.0, max = -0.01) double imc
    ) {
        return assertThrows(IllegalArgumentException.class,
                () -> ClassificarIMC.classificar(imc)) != null;
    }
}

