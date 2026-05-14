package br.edu.ifpb.es.tds;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static br.edu.ifpb.es.tds.ClassificacaoTriangulo.Classificacao.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClassificacaoTrianguloParameterizedTest {

	private ClassificacaoTriangulo ct;

	@BeforeEach
	public void setUp() {
		ct = new ClassificacaoTriangulo();
	}

	@ParameterizedTest(name = "{0}, {1}, {2} => {3}")
	@MethodSource("deveClassificarTrianguloCorretamente")
	void deveClassificarTrianguloCorretamente(int lado1, int lado2, int lado3, ClassificacaoTriangulo.Classificacao esperado, String mensagem) {
		ClassificacaoTriangulo.Classificacao res = ct.getClassificacaoTriangulo(lado1, lado2, lado3);
		assertEquals(esperado, res, mensagem);
	}

	static Stream<Arguments> deveClassificarTrianguloCorretamente() {
		return Stream.of(
				Arguments.of(2, 4, 5, ESCALENO, "Era esperado um triângulo escaleno válido."),
				Arguments.of(5, 5, 5, EQUILATERO, "Era esperado um triângulo equilátero válido."),
				Arguments.of(5, 5, 8, ISOCELES, "Era esperado um triângulo isóceles válido."),
				Arguments.of(3, 3, 4, ISOCELES, "Era esperado um triângulo isóceles válido."),
				Arguments.of(3, 4, 3, ISOCELES, "Era esperado um triângulo isóceles válido."),
				Arguments.of(4, 3, 3, ISOCELES, "Era esperado um triângulo isóceles válido."),
				Arguments.of(0, 4, 5, INVALIDO, "Era esperado um triângulo inválido."),
				Arguments.of(4, 0, 5, INVALIDO, "Era esperado um triângulo inválido."),
				Arguments.of(4, 5, 0, INVALIDO, "Era esperado um triângulo inválido."),
				Arguments.of(-1, 4, 5, INVALIDO, "Era esperado um triângulo inválido."),
				Arguments.of(4, -1, 5, INVALIDO, "Era esperado um triângulo inválido."),
				Arguments.of(4, 5, -1, INVALIDO, "Era esperado um triângulo inválido."),
				Arguments.of(1, 2, 3, INVALIDO, "Era esperado um triângulo inválido."),
				Arguments.of(1, 3, 2, INVALIDO, "Era esperado um triângulo inválido."),
				Arguments.of(3, 1, 2, INVALIDO, "Era esperado um triângulo inválido."),
				Arguments.of(12, 15, 30, INVALIDO, "Era esperado um triângulo inválido."),
				Arguments.of(15, 12, 30, INVALIDO, "Era esperado um triângulo inválido."),
				Arguments.of(15, 30, 12, INVALIDO, "Era esperado um triângulo inválido."),
				Arguments.of(0, 0, 0, INVALIDO, "Era esperado um triângulo inválido."),
				Arguments.of(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, EQUILATERO, "Era esperado um triângulo equilátero.")
		);
	}

}
