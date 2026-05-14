package br.edu.ifpb.es.tds;


import static br.edu.ifpb.es.tds.ClassificacaoTriangulo.Classificacao.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ClassificacaoTrianguloTest {

	private ClassificacaoTriangulo ct;

	@BeforeEach
	public void setUp() {
		ct = new ClassificacaoTriangulo();
	}

	/**
	 * Caso de teste que representa um triângulo escaleno válido (Obs: Casos de
	 * teste como 1, 2, 3 não conta, pois não é um triângulo válido).
	 */
	@Test
	public void trianguloEscalenoValido() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(2, 4, 5);
		assertEquals(ESCALENO, res, "Era esperado um triângulo escaleno válido.");
	}

	/**
	 * Caso de teste que representa um triângulo equilátero válido;
	 */
	@Test
	public void trianguloEquilateroValido() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(5, 5, 5);
		assertEquals(EQUILATERO, res, "Era esperado um triângulo equilátero válido.");
	}

	/**
	 * Caso de teste que representa um triângulo isóceles (Obs: Casos de teste
	 * como 2, 2, 4 não conta, pois não é um triângulo válido);
	 */
	@Test
	public void trianguloIsocelesValido() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(5, 5, 8);
		assertEquals(ISOCELES, res, "Era esperado um triângulo isóceles válido.");
	}

	/**
	 * Pelo menos três casos de teste que representa um triângulo isóceles
	 * válido, de modo que tenhas testado todas as permutações com dois lados
	 * iguais (por exemplo, 3, 3, 4; 3, 4, 3; e 4, 3, 3);
	 */
	@Test
	public void trianguloIsocelesValidoPerm1() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(3, 3, 4);
		assertEquals(ISOCELES, res, "Era esperado um triângulo isóceles válido.");

	}

	/**
	 * Pelo menos três casos de teste que representa um triângulo isóceles
	 * válido, de modo que tenhas testado todas as permutações com dois lados
	 * iguais (por exemplo, 3, 3, 4; 3, 4, 3; e 4, 3, 3);
	 */
	@Test
	public void trianguloIsocelesValidoPerm2() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(3, 4, 3);
		assertEquals(ISOCELES, res, "Era esperado um triângulo isóceles válido.");

	}

	/**
	 * Pelo menos três casos de teste que representa um triângulo isóceles
	 * válido, de modo que tenhas testado todas as permutações com dois lados
	 * iguais (por exemplo, 3, 3, 4; 3, 4, 3; e 4, 3, 3);
	 */
	@Test
	public void trianguloIsocelesValidoPerm3() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(4, 3, 3);
		assertEquals(ISOCELES, res, "Era esperado um triângulo isóceles válido.");
	}

	/**
	 * Caso de teste onde um dos lados é zero;
	 */
	@Test
	public void trianguloInvalidoLadoZeroPerm1() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(0, 4, 5);
		assertEquals(INVALIDO, res, "Era esperado um triângulo inválido.");
	}

	/**
	 * Caso de teste onde um dos lados é zero;
	 */
	@Test
	public void trianguloInvalidoLadoZeroPerm2() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(4, 0, 5);
		assertEquals(INVALIDO, res, "Era esperado um triângulo inválido.");
	}

	/**
	 * Caso de teste onde um dos lados é zero;
	 */
	@Test
	public void trianguloInvalidoLadoZeroPerm3() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(4, 5, 0);
		assertEquals(INVALIDO, res, "Era esperado um triângulo inválido.");
	}

	/**
	 * Caso de teste onde um dos lados é negativo;
	 */
	@Test
	public void trianguloInvalidoLadoNegativoPerm1() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(-1, 4, 5);
		assertEquals(INVALIDO, res, "Era esperado um triângulo inválido.");
	}

	/**
	 * Caso de teste onde um dos lados é negativo;
	 */
	@Test
	public void trianguloInvalidoLadoNegativoPerm2() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(4, -1, 5);
		assertEquals(INVALIDO, res, "Era esperado um triângulo inválido.");
	}

	/**
	 * Caso de teste onde um dos lados é negativo;
	 */
	@Test
	public void trianguloInvalidoLadoNegativoPerm3() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(4, 5, -1);
		assertEquals(INVALIDO, res, "Era esperado um triângulo inválido.");
	}

	/**
	 * Caso de teste com três números maiores que zero, de modo que a soma de
	 * dois deles seja exatamente igual ao terceiro (Ou seja, se o programa
	 * disser que 1, 2 e 3 é um triângulo escaleno, este teria um bug);
	 */
	@Test
	public void trianguloInvalidoSomaDoisLadosIgualAoOutroLado() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(1, 2, 3);
		assertEquals(INVALIDO, res, "Era esperado um triângulo inválido.");
	}

	/**
	 * Pelo menos três casos de teste da categoria 7, de modo que sejam testadas
	 * todas as três permutações onde o tamanho de um lado é igual a soma dos
	 * outros dois (por exemplo, 1, 2, 3; 1, 3, 2; e 3, 1, 2);
	 */
	@Test
	public void trianguloInvalidoSomaDoisLadosIgualAoOutroLadoPerm1() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(1, 2, 3);
		assertEquals(INVALIDO, res, "Era esperado um triângulo inválido.");
	}

	/**
	 * Pelo menos três casos de teste da categoria 7, de modo que sejam testadas
	 * todas as três permutações onde o tamanho de um lado é igual a soma dos
	 * outros dois (por exemplo, 1, 2, 3; 1, 3, 2; e 3, 1, 2);
	 */
	@Test
	public void trianguloInvalidoSomaDoisLadosIgualAoOutroLadoPerm2() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(1, 3, 2);
		assertEquals(INVALIDO, res, "Era esperado um triângulo inválido.");
	}

	/**
	 * Pelo menos três casos de teste da categoria 7, de modo que sejam testadas
	 * todas as três permutações onde o tamanho de um lado é igual a soma dos
	 * outros dois (por exemplo, 1, 2, 3; 1, 3, 2; e 3, 1, 2);
	 */
	@Test
	public void trianguloInvalidoSomaDoisLadosIgualAoOutroLadoPerm3() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(3, 1, 2);
		assertEquals(INVALIDO, res, "Era esperado um triângulo inválido.");
	}

	/**
	 * Caso de teste com três números maiores que zero, de modo que a soma de
	 * dois deles é menor que o terceiro (por exemplo, 1, 2, 4 ou 12, 15, 30);
	 */
	@Test
	public void trianguloInvalidoSomaDoisLadosMenorQueOutroLado() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(12, 15, 30);
		assertEquals(INVALIDO, res, "Era esperado um triângulo inválido.");
	}

	/**
	 * Caso de teste com três números maiores que zero, de modo que a soma de
	 * dois deles é menor que o terceiro (por exemplo, 1, 2, 4 ou 12, 15, 30);
	 */
	@Test
	public void trianguloInvalidoSomaDoisLadosMenorQueOutroLadoPerm1() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(12, 15, 30);
		assertEquals(INVALIDO, res, "Era esperado um triângulo inválido.");
	}

	/**
	 * Caso de teste com três números maiores que zero, de modo que a soma de
	 * dois deles é menor que o terceiro (por exemplo, 1, 2, 4 ou 12, 15, 30);
	 */
	@Test
	public void trianguloInvalidoSomaDoisLadosMenorQueOutroLadoPerm2() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(15, 12, 30);
		assertEquals(INVALIDO, res, "Era esperado um triângulo inválido.");
	}

	/**
	 * Caso de teste com três números maiores que zero, de modo que a soma de
	 * dois deles é menor que o terceiro (por exemplo, 1, 2, 4 ou 12, 15, 30);
	 */
	@Test
	public void trianguloInvalidoSomaDoisLadosMenorQueOutroLadoPerm3() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(15, 30, 12);
		assertEquals(INVALIDO, res, "Era esperado um triângulo inválido.");
	}
	
	/**
	 * Caso de teste onde todos os lados são iguais a zero (i.e. 0, 0, 0);
	 */
	@Test
	public void trianguloInvalidoTodosLadosIguaisAZero() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(0, 0, 0);
		assertEquals(INVALIDO, res, "Era esperado um triângulo inválido.");
	}
	
	@Test
	public void trianguloValidoTodosLadosComMaiorIntegerPossivel() {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
		assertEquals(EQUILATERO, res, "Era esperado um triângulo equilátero.");
	}
}
