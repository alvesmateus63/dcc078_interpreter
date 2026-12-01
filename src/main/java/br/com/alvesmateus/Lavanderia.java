package br.com.alvesmateus;

public class Lavanderia {

    public static String formula = "peso * 12 + taxaEntrega";

    public static double calcularPreco(double peso, double taxaEntrega) {
        String expressao;
        expressao = formula.replace("peso", Double.toString(peso));
        expressao = expressao.replace("taxaEntrega", Double.toString(taxaEntrega));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}
