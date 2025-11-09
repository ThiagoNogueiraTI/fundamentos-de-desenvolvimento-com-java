package br.edu.infnet.thiagogueira.tp2;

import java.util.Scanner;

public class Ex10 {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		int numeroSorteado = (int)(Math.random() * 100) + 1;
		System.out.println("Adivinhe o número sorteado...(entre 1 e 100): ");
		int palpite = in.nextInt();
		
		boolean acertou = false;
		
		do {
			if(numeroSorteado == palpite) {
				System.out.println("---------------------------------------------------------");
				System.out.println("Parabéns você acertou, o número sorteado foi " + palpite);
				System.out.println("--------------------------------------------------------");
				acertou = true;
			} else {
				if(palpite > numeroSorteado) {
					System.out.println("Você errou....o número sorteado é menor que " + palpite);
				} else {
					System.out.println("Você errou....o número sorteado é maior que " + palpite);
				}
				System.out.println("Tente adivinhar novamente: ");
				palpite = in.nextInt();
			}
		} while (acertou == false);
		
		in.close();
	}
}
