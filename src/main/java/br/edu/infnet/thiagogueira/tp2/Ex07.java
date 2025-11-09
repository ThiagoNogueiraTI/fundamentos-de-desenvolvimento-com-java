package br.edu.infnet.thiagogueira.tp2;

import java.util.Scanner;

public class Ex07 {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Digite o seu salário bruto anual: ");
		double salario = in.nextDouble();
		
		double imposto;
		double faixa1 = 29145.60;
		double faixa2 = 33919.80;
		double faixa3 = 45012.60;
		double faixa4 = 55976.16;
		
		if(salario < faixa1) {
			imposto = 0;
		} else if(salario >= faixa1 && salario < faixa2) {
			imposto = (faixa2 - faixa1) * 0.075;
		} else if(salario > faixa2 && salario <= faixa3) {
			imposto = (faixa3 - faixa2) * 0.15 + (faixa2 - faixa1) * 0.075; 
		} else if(salario > faixa3 && salario <= faixa4) {
			imposto = (faixa4 - faixa3) * 0.225 + (faixa3 - faixa2) * 0.15 + (faixa2 - faixa1) * 0.075;
		} else {
			imposto = (salario - faixa4) * 0.275 + (faixa4 - faixa3) * 0.225 + (faixa3 - faixa2) * 0.15 + (faixa2 - faixa1) * 0.075;
		}
		
		System.out.println("------------------------------------");
		System.out.println("Salário bruto anual: " + salario + " reais");
		System.out.println("Imposto a ser pago: " + String.format("%.2f", imposto) + " reais");
		System.out.println("------------------------------------");
		
		in.close();
	}
}
