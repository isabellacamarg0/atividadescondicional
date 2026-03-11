package aulacondicional;
import java.util.Scanner;
public class Atividade2 {

	public static void main(String[] args) {
//OPERAÇÕES ATRIBUIÇÃO		 
		Scanner scanner = new Scanner(System.in);

	        int num1, num2;

	        System.out.println("Digite o primeiro valor:");
	        num1 = scanner.nextInt();

	        System.out.println("Digite o segundo valor:");
	        num2 = scanner.nextInt();

	        int soma = num1 + num2;
	        int subtracao = num1 - num2;
	        int multiplicacao = num1 * num2;
	        int divisao = num1 / num2;

	        System.out.println("Resultado da soma: " + soma);
	        System.out.println("Resultado da subtração: " + subtracao);
	        System.out.println("Resultado da multiplicação: " + multiplicacao);
	        System.out.println("Resultado da divisão: " + divisao);
	}

}
