package br.edu.infnet.thiagogueira.tp2;

import java.util.Date;
import java.util.Scanner;

public class Ex04 {
	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Digite seu dia de nascimento: ");
		int dia = in.nextInt();
		
		System.out.println("Digite seu mês de nascimento: ");
		int mes = in.nextInt();
		
		System.out.println("Digite seu ano de nascimento: ");
		int ano = in.nextInt();
		
		Date dataAniversario = new Date(ano - 1900, mes -1, dia);
		Date dataAtual = new Date();
		
		long tempoMilisegundos = dataAtual.getTime() - dataAniversario.getTime();
		long dias = tempoMilisegundos / (1000 * 60 * 60 * 24);
		
		System.out.println("-------------------------------");
		System.out.println("Você viveu " + dias + " dias");
		System.out.println("-------------------------------");

		in.close();
	
	}
}
