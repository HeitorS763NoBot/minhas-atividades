import java.util.Scanner;
public class Main {
	public static void main (String[] args)
	{
		Scanner leitor = new Scanner(System.in);
		String[] Fruta = new String[5];
			int contAB = 0;
		int contAU = 0;
		int contImpar = 0;
		for (int cont = 0; cont <5; cont++) {
			System.out.println("Qual a " + (cont + 1) + " fruta ");
			Fruta[cont] = leitor.nextLine().toUpperCase();

			if (Fruta[cont].startsWith("A") || Fruta[cont].startsWith("B")) {
				contAB++;
			}
			if (Fruta[cont].endsWith("A") || Fruta[cont].endsWith("U")) {
				contAU++;
			}
			if (Fruta[cont].length() % 2 != 0) {
				contImpar++;
			}
		}
		System.out.println("resultado das frutas que começam com A ou B: " + contAB );
		System.out.println("Resultado das frutas que terminam com A ou U: " + contAU );
		System.out.println("Resultado da quantidade de numeros impars: " + contImpar);
		leitor.close();
	}
}