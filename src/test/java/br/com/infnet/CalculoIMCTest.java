package br.com.infnet;

import br.com.infnet.io.IO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
public class CalculoIMCTest {

    @Test
    @DisplayName("Fluxo completo — entrada válida gera IMC saudável")
    void fluxoCompletoSaudavel() {

        IO io = mock(IO.class);

        when(io.lerLinha()).thenReturn("70", "1.75");

        CalculoIMC.programaIMC(io);

        verify(io).escrever("Insira seu peso: ");
        verify(io).escrever("Insira sua altura: ");

        verify(io).escrever("Seu índice de massa corporal é: 22,86 kg/m²");

        verify(io).escrever("Classificação: Saudável.");

        verifyNoMoreInteractions(io);
    }


    @Test
    @DisplayName("Fluxo completo — IMC resultando em Obesidade Grau III")
    void fluxoObesidadeGrauIII() {
        IO io = mock(IO.class);
        when(io.lerLinha()).thenReturn("120", "1.60");

        CalculoIMC.programaIMC(io);

        verify(io).escrever("Seu índice de massa corporal é: 46,87 kg/m²");
        verify(io).escrever("Classificação: Obesidade Grau III.");
    }

    @Test
    @DisplayName("Peso inválido deve lançar IllegalArgumentException")
    void pesoInvalido() {
        IO io = mock(IO.class);

        when(io.lerLinha()).thenReturn("10", "1.70");

        assertThrows(IllegalArgumentException.class,
                () -> CalculoIMC.programaIMC(io));
    }

    @Test
    @DisplayName("Testando sequência de valores lidos")
    void sequenciaDeEntradas() {
        IO io = mock(IO.class);

        when(io.lerLinha()).thenReturn("80", "1.80");

        CalculoIMC.programaIMC(io);

        verify(io, times(2)).lerLinha();
    }

    @Test
    @DisplayName("Erro no parser deve interromper o programa")
    void entradaNaoNumerica() {
        IO io = mock(IO.class);

        when(io.lerLinha()).thenReturn("abc"); // inválido

        assertThrows(NumberFormatException.class,
                () -> CalculoIMC.programaIMC(io));
    }
}
