package TestesAppCalculadora;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import FontesAppCalculadora.CalculadoraAritmetica;

public class CalculadoraAritmeticaTeste {
//robô de teste
	//Atributos de comparação de resultado
	
	private double resultadoEsperado;
	
//	deixamos static - não vincula em qualquer objeto, fica estático - Precisamos dessas variáveis comuns/globais
	 private static int contadorTeste = 1;
	 private String nomeTeste = "";
	 private double resultadoReal = 0;
	
	//Preparação do teste
	@Before
    public void preparaTeste() {
		contadorTeste = contadorTeste + 1;
        System.out.println("Iniciando o teste número: " + contadorTeste);
        System.out.println(contadorTeste);
    }

    // Encerramento do teste
    @After
    public void encerraTeste() {
    	 System.out.println(nomeTeste);
        System.out.println("Resultado real: " + resultadoReal);
        System.out.println("-----------------------------------");
        
    }
	//Testes de Soma
	@Test
	public void testeSomar2com3() {
		resultadoEsperado = 5;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultadoReal = calc.somar(2, 3);
		nomeTeste = "Teste Somar 2 com 3";
		//Usamos o método da JUnit - para validar se está certo
		assertEquals(resultadoEsperado, resultadoReal, 0.0001);
	}
	@Test
	public void testeSomar5com8() {
		resultadoEsperado = 13;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultadoReal = calc.somar(5, 8);
		nomeTeste = "Teste Somar 5 com 8";
		//Usamos o método da JUnit - para validar se está certo
//		está riscado pois double com double pode dar um erro de 0.000001
		assertEquals(resultadoEsperado, resultadoReal, 0);
	}
	
	@Test
	public void testeDividir3por7() {
		resultadoEsperado = 0.4285;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultadoReal = calc.dividir(3, 7);
		nomeTeste = "Teste Dividir 3 por 7";
		
		assertEquals(resultadoEsperado, resultadoReal, 0.0001);
	}
	
	@Test
	public void testeDividir3por2() {
		resultadoEsperado = 1.5;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultadoReal = calc.dividir(3, 2);
		nomeTeste = "Teste Dividir 3 por 2";
//		aqui funciona pois reduzimos a exigência 
		assertEquals(resultadoEsperado, resultadoReal, 0);
		
	}

}
