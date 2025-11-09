package br.edu.infnet.thiagogueira.tp2;

import java.util.Scanner;

public class Ex03 {
public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		double dolar = 0.19;
		double euro = 0.16;
		double libra = 0.14;
		
		System.out.println("Digite um valor em reais: ");
		double reais = in.nextDouble();
		
		System.out.println("Escolha a moeda de destino digitando o número correspondente: ");
		System.out.println("1 - dólar");
		System.out.println("2 - euro");
		System.out.println("3 - libra");
		
		int opcao = in.nextInt();
		double valorConvertido;
		
		switch (opcao) {
		case 1:
			valorConvertido = reais * dolar;
			System.out.println("-------------------------------------");
			System.out.println(String.format("%.2f", reais) + " reais equivalem a " + String.format("%.2f", valorConvertido) + " dólar");
			System.out.println("-------------------------------------");
			break;
		case 2:
			valorConvertido = reais * euro;
			System.out.println("-------------------------------------");
			System.out.println(String.format("%.2f", reais) + " reais equivalem a " + String.format("%.2f", valorConvertido) + " euro");
			System.out.println("-------------------------------------");
			break;
		case 3:
			valorConvertido = reais * libra;
			System.out.println("-------------------------------------");
			System.out.println(String.format("%.2f", reais) + " reais equivalem a " + String.format("%.2f", valorConvertido) + " libra");
			System.out.println("-------------------------------------");
			break;
		default:
			System.out.println("-------------------------------------");
			System.out.println("Opção inválida");
			System.out.println("-------------------------------------");
			break;
		}
		in.close();
	}
}
