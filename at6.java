package entradados1;
import java.util.Scanner;

public class at6 {

	public static void main(String[] args) {
		Float n1, n2, n3, n4, media;
		Scanner teclado = new Scanner (System.in);
		System.out.print("Digite seu nome: ");
		String nome = teclado.nextLine();
		System.out.print("Escreva a primeira nota: ");
		n1 = teclado.nextFloat();
		System.out.print("Escreva a segunda nota: ");
		n2 = teclado.nextFloat();
		System.out.print("Escreva a terceira nota: ");
		n3 = teclado.nextFloat();
		System.out.print("Escreva a terceira nota: ");
		n4 = teclado.nextFloat();
		media = (n1+n2+n3+n4)/4;
		System.out.println("O Nome do estudante é: "+ nome + "\n");
		System.out.print("A Nota 1 é: " + n1 + "\n");
		System.out.print("A Nota 2 é: " + n2 + "\n");
		System.out.print("A Nota 3 é: " + n3 + "\n");
		System.out.print("A Nota 4 é: " + n4 + "\n");
		System.out.print("A média é: " + media);
	}
}
