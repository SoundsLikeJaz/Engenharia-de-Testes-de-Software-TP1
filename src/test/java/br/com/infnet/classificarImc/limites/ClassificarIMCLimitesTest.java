package br.com.infnet.classificarImc.limites;

import br.com.infnet.util.ClassificarIMC;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ClassificarIMCLimitesTest {

    // -------------------------------------------------------------
    // 1. MAGREZA GRAVE — (0 até <16.0)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 0 deve retornar 'Magreza grave'")
    void magrezaGraveMin() {
        assertEquals("Magreza grave", ClassificarIMC.classificar(0));
    }

    @Test
    @DisplayName("IMC = 15.999 deve retornar 'Magreza grave'")
    void magrezaGraveMaxMenosUm() {
        assertEquals("Magreza grave", ClassificarIMC.classificar(15.999));
    }

    @Test
    @DisplayName("IMC = 16.0 deve retornar 'Magreza moderada'")
    void magrezaGraveMax() {
        assertEquals("Magreza moderada", ClassificarIMC.classificar(16.0));
    }

    // -------------------------------------------------------------
    // 2. MAGREZA MODERADA — [16.0 até <17.0)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 16.0 deve retornar 'Magreza moderada'")
    void magrezaModeradaMin() {
        assertEquals("Magreza moderada", ClassificarIMC.classificar(16.0));
    }

    @Test
    @DisplayName("IMC = 16.999 deve retornar 'Magreza moderada'")
    void magrezaModeradaMaxMenosUm() {
        assertEquals("Magreza moderada", ClassificarIMC.classificar(16.999));
    }

    @Test
    @DisplayName("IMC = 17.0 deve retornar 'Magreza leve'")
    void magrezaModeradaMax() {
        assertEquals("Magreza leve", ClassificarIMC.classificar(17.0));
    }

    // -------------------------------------------------------------
    // 3. MAGREZA LEVE — [17.0 até <18.5)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 17.0 deve retornar 'Magreza leve'")
    void magrezaLeveMin() {
        assertEquals("Magreza leve", ClassificarIMC.classificar(17.0));
    }

    @Test
    @DisplayName("IMC = 18.499 deve retornar 'Magreza leve'")
    void magrezaLeveMaxMenosUm() {
        assertEquals("Magreza leve", ClassificarIMC.classificar(18.499));
    }

    @Test
    @DisplayName("IMC = 18.5 deve retornar 'Saudável'")
    void magrezaLeveMax() {
        assertEquals("Saudável", ClassificarIMC.classificar(18.5));
    }

    // -------------------------------------------------------------
    // 4. SAUDÁVEL — [18.5 até <25.0)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 18.5 deve retornar 'Saudável'")
    void saudavelMin() {
        assertEquals("Saudável", ClassificarIMC.classificar(18.5));
    }

    @Test
    @DisplayName("IMC = 24.999 deve retornar 'Saudável'")
    void saudavelMaxMenosUm() {
        assertEquals("Saudável", ClassificarIMC.classificar(24.999));
    }

    @Test
    @DisplayName("IMC = 25.0 deve retornar 'Sobrepeso'")
    void saudavelMax() {
        assertEquals("Sobrepeso", ClassificarIMC.classificar(25.0));
    }

    // -------------------------------------------------------------
    // 5. SOBREPESO — [25.0 até <30.0)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 25.0 deve retornar 'Sobrepeso'")
    void sobrepesoMin() {
        assertEquals("Sobrepeso", ClassificarIMC.classificar(25.0));
    }

    @Test
    @DisplayName("IMC = 29.999 deve retornar 'Sobrepeso'")
    void sobrepesoMaxMenosUm() {
        assertEquals("Sobrepeso", ClassificarIMC.classificar(29.999));
    }

    @Test
    @DisplayName("IMC = 30.0 deve retornar 'Obesidade Grau I'")
    void sobrepesoMax() {
        assertEquals("Obesidade Grau I", ClassificarIMC.classificar(30.0));
    }

    // -------------------------------------------------------------
    // 6. OBESIDADE GRAU I — [30.0 até <35.0)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 30.0 deve retornar 'Obesidade Grau I'")
    void obesidadeGImin() {
        assertEquals("Obesidade Grau I", ClassificarIMC.classificar(30.0));
    }

    @Test
    @DisplayName("IMC = 34.999 deve retornar 'Obesidade Grau I'")
    void obesidadeGImaxMenosUm() {
        assertEquals("Obesidade Grau I", ClassificarIMC.classificar(34.999));
    }

    @Test
    @DisplayName("IMC = 35.0 deve retornar 'Obesidade Grau II'")
    void obesidadeGImax() {
        assertEquals("Obesidade Grau II", ClassificarIMC.classificar(35.0));
    }

    // -------------------------------------------------------------
    // 7. OBESIDADE GRAU II — [35.0 até <40.0)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 35.0 deve retornar 'Obesidade Grau II'")
    void obesidadeGIImin() {
        assertEquals("Obesidade Grau II", ClassificarIMC.classificar(35.0));
    }

    @Test
    @DisplayName("IMC = 39.999 deve retornar 'Obesidade Grau II'")
    void obesidadeGIImaxMenosUm() {
        assertEquals("Obesidade Grau II", ClassificarIMC.classificar(39.999));
    }

    @Test
    @DisplayName("IMC = 40.0 deve retornar 'Obesidade Grau III'")
    void obesidadeGIImax() {
        assertEquals("Obesidade Grau III", ClassificarIMC.classificar(40.0));
    }

    // -------------------------------------------------------------
    // 8. OBESIDADE GRAU III — [40.0 até infinito)
    // -------------------------------------------------------------
    @Test
    @DisplayName("IMC = 40.0 deve retornar 'Obesidade Grau III'")
    void obesidadeGIIImin() {
        assertEquals("Obesidade Grau III", ClassificarIMC.classificar(40.0));
    }

    @Test
    @DisplayName("IMC muito alto deve retornar 'Obesidade Grau III'")
    void obesidadeGIIIalta() {
        assertEquals("Obesidade Grau III", ClassificarIMC.classificar(500.0));
    }

    @Test
    @DisplayName("IMC negativo deve lançar exceção")
    void imcNegativo() {
        assertThrows(IllegalArgumentException.class,
                () -> ClassificarIMC.classificar(-1));
    }
}

