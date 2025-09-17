package aula05Teste;

public class Carro {
public static void main(String[] args) {
	Ferrari carro1 =new Ferrari();
	Ferrari carro2 =new Ferrari();
	
	carro1.ligar();
	carro1.desligar();
	carro1.manobrar();
	carro1.engatar();
	carro1.acelerar();
	carro1.frear();
	
	System.out.println("");
	
	carro2.ligar();
	carro2.desligar();
	carro2.manobrar();
	carro2.engatar();
	carro2.acelerar();
	carro2.frear();
	
}
}
