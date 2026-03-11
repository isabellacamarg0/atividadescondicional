package aulacondicional;
import java.util.Scanner;
public class Exemplo1 {
	public static void main(String[] args) {
		
//ESTRUTURA PADRÃO CONDICIONAL (Condição "se" =if)
		Scanner ler = new Scanner (System.in);
		int numero;
		
		System.out.println ("Informe o número: ");
		numero= ler.nextInt();
		if (numero>10);{
			System.out.println ("O número é maior que 10");	
		}
ler.close();
	}

}