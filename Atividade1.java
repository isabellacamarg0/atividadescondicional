package aulacondicional;

import java.util.Scanner;

public class Atividade1 {
	public static void main(String[] args) {

//COMPARAÇÃO DE VALORES
		
		Scanner scanner = new Scanner(System.in);

        int valor1;
        int valor2;

        System.out.println("Digite o primeiro valor:");
        valor1 = scanner.nextInt();

        System.out.println("Digite o segundo valor:");
        valor2 = scanner.nextInt();

        System.out.println("valor1 == valor2: " + (valor1 == valor2));
        System.out.println("valor1 != valor2: " + (valor1 != valor2));
        System.out.println("valor1 > valor2: " + (valor1 > valor2));
        System.out.println("valor1 < valor2: " + (valor1 < valor2));
        System.out.println("valor1 >= valor2: " + (valor1 >= valor2));
        System.out.println("valor1 <= valor2: " + (valor1 <= valor2));

        scanner.close();
    }
	}