package br.com.infnet.classificarImc.particoes;

import br.com.infnet.util.ClassificarIMC;
import net.jqwik.api.*;
import net.jqwik.api.constraints.DoubleRange;

import static org.junit.jupiter.api.Assertions.*;

public class ClassificarIMCParticoesJqwikTest {

    // -------------------------------------------------------------
    // PARTIÇÕES VÁLIDAS — valores típicos dentro das faixas
    // -------------------------------------------------------------

    @Property
    @Label("Partição: Magreza grave — valores típicos (< 16)")
    boolean particaoMagrezaGrave(
            @ForAll @DoubleRange(min = 0.0, max = 15.9) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Magreza grave");
    }

    @Property
    @Label("Partição: Magreza moderada — valores típicos [16.0, 17.0)")
    boolean particaoMagrezaModerada(
            @ForAll @DoubleRange(min = 16.0, max = 16.9) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Magreza moderada");
    }

    @Property
    @Label("Partição: Magreza leve — valores típicos [17.0, 18.5)")
    boolean particaoMagrezaLeve(
            @ForAll @DoubleRange(min = 17.0, max = 18.4) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Magreza leve");
    }

    @Property
    @Label("Partição: Saudável — valores típicos [18.5, 25.0)")
    boolean particaoSaudavel(
            @ForAll @DoubleRange(min = 18.5, max = 24.9) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Saudável");
    }

    @Property
    @Label("Partição: Sobrepeso — valores típicos [25.0, 30.0)")
    boolean particaoSobrepeso(
            @ForAll @DoubleRange(min = 25.0, max = 29.9) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Sobrepeso");
    }

    @Property
    @Label("Partição: Obesidade Grau I — valores típicos [30.0, 35.0)")
    boolean particaoObesidadeGI(
            @ForAll @DoubleRange(min = 30.0, max = 34.9) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Obesidade Grau I");
    }

    @Property
    @Label("Partição: Obesidade Grau II — valores típicos [35.0, 40.0)")
    boolean particaoObesidadeGII(
            @ForAll @DoubleRange(min = 35.0, max = 39.9) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Obesidade Grau II");
    }

    @Property
    @Label("Partição: Obesidade Grau III — valores típicos (>= 40)")
    boolean particaoObesidadeGIII(
            @ForAll @DoubleRange(min = 40.0, max = 1000.0) double imc
    ) {
        return ClassificarIMC.classificar(imc).equals("Obesidade Grau III");
    }


    // -------------------------------------------------------------
    // PARTIÇÃO INVÁLIDA — negativo
    // -------------------------------------------------------------

    @Property
    @Label("Partição inválida: IMC negativo deve lançar exceção")
    boolean particaoInvalidaNegativa(
            @ForAll @DoubleRange(min = -1000.0, max = -0.1) double imcInvalido
    ) {
        return assertThrows(IllegalArgumentException.class,
                () -> ClassificarIMC.classificar(imcInvalido)) != null;
    }
}
