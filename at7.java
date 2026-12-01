package entradados1;
import java.util.Scanner;

public class at7 {
	
	public static void main(String[] args) {
		float preco, preco_novo;
		Scanner teclado = new Scanner(System.in);
		System.out.print("Preço antigo: R$");
		preco = teclado.nextFloat();
		
		preco_novo = preco - (preco/10); 
		System.out.println("Seu novo preço é: R$" + preco_novo);	
		
	}

}

