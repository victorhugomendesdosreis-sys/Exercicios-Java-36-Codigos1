package Victorhugomendesdosreis;

import java.util.Scanner;

public class victor_6x36 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("ALUNO: Victor Hugo Mendes dos Reis - RA: 0028082"); 

		 

	        String senhaCadastrada = "java123"; // senha cadastrada no sistema 

	 

	        Scanner sc = new Scanner(System.in); 

	        System.out.print("Digite a senha: "); 

	        String senhaDigitada = sc.nextLine(); // lê a senha digitada 

	 

	        // equals() compara o conteúdo das Strings 

	        if (senhaDigitada.equals(senhaCadastrada)) { 

	            System.out.println("Senha correta! Acesso liberado."); 

	        } else { 

	            System.out.println("Senha incorreta! Acesso negado."); 

	        } 

	        sc.close(); 

	    } 
	}


