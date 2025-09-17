package aula05Teste;

public class Calculando implements Calculos {

	private double num01;
	private double num02;

	public Calculando(double num01, double num02) {
		this.num01 = num01;
		this.num02 = num02;
	}

	public double somar() {
		double resultadoSoma = num01 + num02;
		System.out.println("O resultado da soma é " + resultadoSoma);
		return resultadoSoma;
	}

	public double sub() {
		double resultadoSub = num01 - num02;
		System.out.println("O resultado da Subtração é" + resultadoSub);
		return resultadoSub;
	}

	public double multi() {
		double resultadoMulti = num01 * num02;
		System.out.println("O resultado da Multiplicação é" + resultadoMulti);
		return resultadoMulti;
	}

	public int div() {
		double resultadoDiv = num01 / num02;
		System.out.println("O resultado da Divisão é" + resultadoDiv);
		return 0;
	}

	public int exp() {
		        int resultado = (int) Math.pow(num01, num02);
		        System.out.println("⚡ " + num01 + " ^ " + num02 + " = " + resultado);
		        return resultado;
		    }
	}

