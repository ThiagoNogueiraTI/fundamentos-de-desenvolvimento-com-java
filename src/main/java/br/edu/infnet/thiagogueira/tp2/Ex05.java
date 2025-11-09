package br.edu.infnet.thiagogueira.tp2;

import java.util.Scanner;

public class Ex05 {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Informe o valor da compra: ");
		double valor = in.nextDouble();
		
		double valorFinal;
		
		if(valor > 1000) {
			valorFinal = valor * 0.9;
		}else if(valor < 500) {
			valorFinal = valor;
		} else {
			valorFinal = valor * 0.95;
		}
		
		System.out.println("---------------------------------");
		System.out.println("Valor do produto: " + valor);
		System.out.println("Valor final do produto: " + valorFinal);
		System.out.println("---------------------------------");

		in.close();
	}	
	
}
