package br.edu.ifpb.es.tds;

public class ClassificacaoTriangulo {

	public enum Classificacao {
		INVALIDO, ESCALENO, ISOCELES, EQUILATERO
	}

	public static final int INVALIDO = -1;
	public static final int ESCALENO = 1;
	public static final int ISOCELES = 2;
	public static final int EQUILATERO = 3;

	public Classificacao getClassificacaoTriangulo(int a1, int b1, int c1) {

		long a = a1;
		long b = b1;
		long c = c1;

		if (a + b <= c) {
			return Classificacao.INVALIDO;
		}

		if (a + c <= b) {
			return Classificacao.INVALIDO;
		}

		if (c + b <= a) {
			return Classificacao.INVALIDO;
		}

		if (a != b && b != c && c != a) {
			return Classificacao.ESCALENO;
		}

		if (a == b && b == c) {
			return Classificacao.EQUILATERO;
		}

		return Classificacao.ISOCELES;
	}
	
}
