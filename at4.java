package entradados1;
import java.util.Scanner;

public class at4 {
	
	public static void main(String[] args) {
		int celsius, fahrenheit;
		Scanner teclado = new Scanner(System.in);
		System.out.print("Temperatura em celsius: ");
		celsius = teclado.nextInt();
		
		System.out.println("Celsius = "+ celsius);	
		fahrenheit = (9 * celsius + 160)/5;
		System.out.println("Fahrenheit = "+ fahrenheit);	
		
	}

}
