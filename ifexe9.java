package if_else;

public class ifexe9 {
	public static void main(String[] args) {
		int i;
		int j, fator=1;
		
		for(i=1;i<=10;i++) {
			for(j=i;j<=i;j++) {
				fator=fator*i;
				System.out.println(i + "! = " + fator);
			}
		}
		
	}
}
