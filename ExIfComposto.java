package aulacondicional;

import java.util.Scanner;

public class ExIfComposto {
	public static void main(String[] args) {

// ESTRUTURA PADRÃO CONDICIONAL 
		Scanner ler = new Scanner(System.in);
		int numero;
		
		System.out.println("Informe o número");
		numero= ler.nextInt();
		
		if (numero> 0) {
        System.out.println("O número é positivo");
		}
		else if (numero== 0) {
		System.out.println("O número é negativo");	
		}
		else {
            System.out.println("O número é negativo");
		}
}
}