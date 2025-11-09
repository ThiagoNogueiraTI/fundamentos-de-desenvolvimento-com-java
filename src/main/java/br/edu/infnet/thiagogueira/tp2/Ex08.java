package br.edu.infnet.thiagogueira.tp2;

import java.util.Scanner;

public class Ex08 {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Digite o comprimento do primeiro lado do triângulo: ");
		double lado1 = in.nextDouble();
		
		System.out.println("Digite o comprimento do segundo lado do triângulo: ");
		double lado2 = in.nextDouble();
		
		System.out.println("Digite o comprimento do terceiro lado do triângulo: ");
		double lado3 = in.nextDouble();
		
		if(lado1 == lado2 && lado2 == lado3) {
			System.out.println("-------------------------");
			System.out.println("O triângulo é equilátero");
			System.out.println("-------------------------");
		} else if(lado1 != lado2 && lado1 != lado3 && lado2 != lado3) {
			System.out.println("-------------------------");
			System.out.println("O triângulo é escaleno");
			System.out.println("-------------------------");
		} else {
			System.out.println("-------------------------");
			System.out.println("O triângulo é isósceles");
			System.out.println("-------------------------");
		}
		in.close();
	}
}
