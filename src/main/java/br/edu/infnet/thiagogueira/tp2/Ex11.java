package br.edu.infnet.thiagogueira.tp2;

import java.util.Scanner;

public class Ex11 {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Digite um valor inicial inteiro: ");
		int numero = in.nextInt();
		
		System.out.println("Digite um valor de incremento inteiro: ");
		int incremento = in.nextInt();
		
		System.out.println("-----------------------------------------------------------------------------");
		System.out.print(numero);
		do {
			numero = numero + incremento;
			if(numero <= 100) {
				System.out.print(", " + numero);
			}
		} while (numero < 100);
		in.close();
	}
}
