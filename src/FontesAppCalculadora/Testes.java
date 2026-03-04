package FontesAppCalculadora;


public class Testes {
	 public static void main(String[] args) {

	        // Criando objeto da outra classe
	        CalculadoraAritmetica calculadora = new CalculadoraAritmetica();

	        // Executando métodos
	        System.out.println("Soma: " + calculadora.somar(10, 5));
	        //Negativos
	        System.out.println("Soma: " + calculadora.somar(-10, -5));
	        
	        System.out.println("Subtração: " + calculadora.subtrair(10, 5));
	        
	        System.out.println("Multiplicação: " + calculadora.multiplicar(10, 5));
	        
	        //negativo
	        System.out.println("Multiplicação: " + calculadora.multiplicar(10, -1));
	        //por 0
	        
	        System.out.println("Divisão: " + calculadora.dividir(10, 0));
	        //por 0 
	        System.out.println("Divisão: " + calculadora.dividir(10, 0));
	    }
}
