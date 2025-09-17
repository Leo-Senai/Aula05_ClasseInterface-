package aula05Teste;

public class TesteCalculadora {
public static void main(String[] args) {
	
        System.out.println("TESTANDO CALCULADORA ");
        
        Calculando calc = new Calculando(10.5 , 4.0);
        
        calc.somar();
        calc.sub();
        calc.multi();
        calc.div();
        calc.exp();
    }
}

