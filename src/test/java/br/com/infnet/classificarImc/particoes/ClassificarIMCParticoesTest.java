package br.com.infnet.classificarImc.particoes;

import br.com.infnet.util.ClassificarIMC;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClassificarIMCParticoesTest {

    // -------------------------------------------------------------
    // PARTIÇÕES VÁLIDAS
    // Cada teste escolhe um valor típico dentro da faixa.
    // -------------------------------------------------------------

    @Test
    @DisplayName("IMC típico 10 → Magreza grave")
    void particaoMagrezaGrave() {
        assertEquals("Magreza grave", ClassificarIMC.classificar(10.0));
    }

    @Test
    @DisplayName("IMC típico 16.5 → Magreza moderada")
    void particaoMagrezaModerada() {
        assertEquals("Magreza moderada", ClassificarIMC.classificar(16.5));
    }

    @Test
    @DisplayName("IMC típico 18.0 → Magreza leve")
    void particaoMagrezaLeve() {
        assertEquals("Magreza leve", ClassificarIMC.classificar(18.0));
    }

    @Test
    @DisplayName("IMC típico 22 → Saudável")
    void particaoSaudavel() {
        assertEquals("Saudável", ClassificarIMC.classificar(22.0));
    }

    @Test
    @DisplayName("IMC típico 27 → Sobrepeso")
    void particaoSobrepeso() {
        assertEquals("Sobrepeso", ClassificarIMC.classificar(27.0));
    }

    @Test
    @DisplayName("IMC típico 32 → Obesidade Grau I")
    void particaoObesidadeGI() {
        assertEquals("Obesidade Grau I", ClassificarIMC.classificar(32.0));
    }

    @Test
    @DisplayName("IMC típico 37 → Obesidade Grau II")
    void particaoObesidadeGII() {
        assertEquals("Obesidade Grau II", ClassificarIMC.classificar(37.0));
    }

    @Test
    @DisplayName("IMC típico 50 → Obesidade Grau III")
    void particaoObesidadeGIII() {
        assertEquals("Obesidade Grau III", ClassificarIMC.classificar(50.0));
    }

    // -------------------------------------------------------------
    // PARTIÇÕES INVÁLIDAS
    // Valores fora de todos os intervalos (ex.: negativos)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC negativo deve lançar exceção")
    void particaoInvalidaNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> ClassificarIMC.classificar(-5.0));
    }
}
