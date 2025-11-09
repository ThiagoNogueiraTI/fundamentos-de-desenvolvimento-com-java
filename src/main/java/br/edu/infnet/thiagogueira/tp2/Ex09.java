package br.edu.infnet.thiagogueira.tp2;

import java.util.Scanner;

	public class Ex09 {

	public static void main(String[] args) {
		
		Scanner in = new Scanner(System.in);
		
		System.out.println("Cadastre uma senha: ");
		String senha = in.nextLine();
		
		System.out.println("Confirme a senha: ");
		String senhaConfirmacao = in.nextLine();
		
		boolean confirmacao = true;
		
		if(!senha.equals(senhaConfirmacao)) {
			confirmacao = false;
		}
		
		while (confirmacao == false) {
			System.out.println("Senha incorreta");
			System.out.println("Confirme a senha novamente: ");
			senhaConfirmacao = in.nextLine();
			if(senha.equals(senhaConfirmacao)) {
				confirmacao = true;
			}
		}	
		
		System.out.println("---------------------------------------");
		System.out.println("Senha confirmada com sucesso");
		System.out.println("---------------------------------------");
		
		in.close();
	}
}
