package FontesAppCalculadora;

public class CalculadoraAritmetica {

    private double resultadoConta;

   

    public double somar(double parametro1, double parametro2) {
        resultadoConta = parametro1 + parametro2;
        return resultadoConta;
    }

    public double subtrair(double parametro1, double parametro2) {
        resultadoConta = parametro1 - parametro2;
        return resultadoConta;
    }

    public double multiplicar(double parametro1, double parametro2) {
        resultadoConta = parametro1 * parametro2;
        return resultadoConta;
    }

    public double dividir(double parametro1, double parametro2) {
        if (parametro2 == 0) {
            throw new ArithmeticException("Não é possível dividir por zero.");
        }
        resultadoConta = parametro1 / parametro2; // divisão inteira
        return resultadoConta;
    }

    public double getResultadoConta() {
        return resultadoConta;
    }
}