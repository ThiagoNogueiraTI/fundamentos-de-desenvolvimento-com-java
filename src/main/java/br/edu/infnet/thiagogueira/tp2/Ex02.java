package br.edu.infnet.thiagogueira.tp2;

import java.util.Scanner;

public class Ex02 {
public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Digite a primeira nota: ");
		double nota1 = in.nextDouble();
		
		System.out.println("Digite a segunda nota: ");
		double nota2 = in.nextDouble();
		
		System.out.println("Digite a terceira nota: ");
		double nota3 = in.nextDouble();
		
		System.out.println("Digite a quarta nota: ");
		double nota4 = in.nextDouble();
		
		double media = (nota1 + nota2 + nota3 + nota4) / 4;
		String status;
		
		if(media >= 7) {
			status = "Aprovado";
		} else if(media < 5) {
			status = "Reprovado";
		} else {
			status = "Recuperação";
		}
		
		System.out.println("-------------------------------");
		System.out.println("Primeira nota: " + nota1);
		System.out.println("Segunda nota: " + nota2);
		System.out.println("Terceira nota: " + nota3);
		System.out.println("Quarta nota: " + nota4);
		System.out.println("Média aritmética: " + String.format("%.2f", media));
		System.out.println("Status final: " + status);
		System.out.println("-------------------------------");

		in.close();
	}
}
