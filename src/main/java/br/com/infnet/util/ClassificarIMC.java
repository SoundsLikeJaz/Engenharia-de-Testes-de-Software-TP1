package br.com.infnet.util;

public enum ClassificarIMC {
    MAGREZA_GRAVE(0, 16.0, "Magreza grave"),
    MAGREZA_MODERADA(16.0, 17.0, "Magreza moderada"),
    MAGREZA_LEVE(17.0, 18.5, "Magreza leve"),
    SAUDAVEL(18.5, 25.0, "Saudável"),
    SOBREPESO(25.0, 30.0, "Sobrepeso"),
    OBESIDADE_GRAU_I(30.0, 35.0, "Obesidade Grau I"),
    OBESIDADE_GRAU_II(35.0, 40.0, "Obesidade Grau II"),
    OBESIDADE_GRAU_III(40.0, Double.MAX_VALUE, "Obesidade Grau III");

    private final double min;
    private final double max;
    private final String descricao;

    ClassificarIMC(double min, double max, String descricao) {
        this.min = min;
        this.max = max;
        this.descricao = descricao;
    }

    public static String classificar(double imc) {
        for (ClassificarIMC c : values()) {
            if (imc >= c.min && imc < c.max) {
                return c.descricao;
            }
        }
        throw new IllegalArgumentException("IMC inválido: " + imc);
    }
}
