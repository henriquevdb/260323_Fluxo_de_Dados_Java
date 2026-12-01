package entradados1;
import java.util.Scanner;

public class at3 {
	
	public static void main(String[] args) {
		float dolar, real;
		Scanner teclado = new Scanner(System.in);
		System.out.print("Cotação do Dólar: ");
		dolar = teclado.nextFloat();
		System.out.print("Digite sua quantidade em reais: ");
		real = teclado.nextFloat();
		
		System.out.println("Seu dinheiro em dólares é: R$" + (real/dolar));	
		
	}

}
