package br.edu.infnet.thiagogueira.tp2;

import java.util.Scanner;

public class Ex01 {
	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Digite seu nome completo: ");
		String nome = in.nextLine();
		
		System.out.println("Digite sua idade: ");	
		String idade;
		
		if(!in.hasNextInt()) {
			System.out.println("A idade está inválida!!!");
			idade = "Inválida";
			in.nextLine();
		} else {
			idade = in.nextLine();
			if(Integer.parseInt(idade) < 0) {
				System.out.println("A idade está inválida!!!");
			}
		}
		
		System.out.println("Digite o nome da sua mãe: ");
		String nomeMae = in.nextLine();
		
		System.out.println("Digite o nome do seu pai: ");
		String nomePai = in.nextLine();
		
		System.out.println("------------------------------------------------------------------------");
		System.out.println("Seu nome: " + nome);
		System.out.println("Sua idade: " + idade);
		System.out.println("Nome da mãe: " + nomeMae);
		System.out.println("Nome do pai: " + nomePai);
		
		nomeMae = nomeMae.replace(" ", "");
		nomePai = nomePai.replace(" ", "");
		
		if(nome.length() > nomeMae.length() && nome.length() > nomePai.length()) {
			System.out.println("O nome do usuário tem mais letras que o nome da mãe e o nome do pai");
		} else if (nome.length() > nomeMae.length()) {
			System.out.println("O nome do usuário tem mais letras que o nome da mãe");
		}else if (nome.length() > nomePai.length()) {
			System.out.println("O nome do usuário tem mais letras que o nome do pai");
		} else {
			System.out.println("O nome do usuário tem menos letras que o nome da mãe e o nome do pai");
		}
		
		System.out.println("------------------------------------------------------------------------");
		in.close();
	}
}
