package br.edu.infnet.thiagogueira.tp2;

import java.util.Scanner;

public class Ex12 {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		System.out.println("Digite uma frase: ");
		String frase = in.nextLine();
		
		String[] palavras = frase.split(" ");
		int contagem = 0;
		
		for(int i = 0; i < palavras.length; i++) {
			contagem = contagem +1;
		}
		
		System.out.println("---------------------------");
		System.out.println("Sua frase tem " + contagem + " palavras");
		System.out.println("---------------------------");

		in.close();
	}
}
