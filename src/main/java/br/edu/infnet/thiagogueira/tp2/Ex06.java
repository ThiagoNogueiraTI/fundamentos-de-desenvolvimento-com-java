package br.edu.infnet.thiagogueira.tp2;

import java.util.Scanner;

public class Ex06 {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Digite um ano: ");
		int ano = in.nextInt();
		
		if(ano % 4 == 0) {
			if(ano % 100 == 0) {
				if(ano % 400 == 0) {
					System.out.println("---------------------");
					System.out.println("O ano é bissexto");
					System.out.println("---------------------");
				} else {
					System.out.println("---------------------");
					System.out.println("O ano não é bissexto");
					System.out.println("---------------------");
				}
			} else {
				System.out.println("---------------------");
				System.out.println("O ano é bissexto");
				System.out.println("---------------------");
			}
		} else {
			System.out.println("---------------------");
			System.out.println("O ano não é bissexto");
			System.out.println("---------------------");
		}
		
		in.close();
	}
}
