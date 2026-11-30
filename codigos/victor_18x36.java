package Victorhugomendesdosreis;

import java.util.Scanner;

public class victor_18x36 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("ALUNO: Victor Hugo Mendes dos Reis - RA: 0028082"); 

		 

	        Scanner sc = new Scanner(System.in); 

	        String senhaCorreta = "willianébrita"; 

	        String senhaDigitada = ""; // começa vazia para entrar no laço 

	 

	        // Repete enquanto a senha digitada for diferente da correta 

	        while (!senhaDigitada.equals(senhaCorreta)) { 

	            System.out.print("Digite a senha: "); 

	            senhaDigitada = sc.nextLine(); 

	            if (!senhaDigitada.equals(senhaCorreta)) { 

	                System.out.println("Senha incorreta! Tente novamente."); 

	            } 

	        } 

	        System.out.println("Senha correta! Acesso liberado."); 

	        sc.close(); 

	    } 
	}


