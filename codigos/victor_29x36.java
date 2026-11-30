package Victorhugomendesdosreis;

import java.util.Scanner;

public class victor_29x36 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("ALUNO: Victor Hugo Mendes dos Reis - RA: 0028082"); 

		 

	        Scanner sc = new Scanner(System.in); 

	        System.out.print("Digite um número inteiro não negativo: "); 

	        int n = sc.nextInt(); 

	 

	        if (n < 0) { 

	            System.out.println("Fatorial não existe para número negativo!"); 

	        } else { 

	            long fatorial = 1; // 0! = 1 e 1! = 1 

	            for (int i = 2; i <= n; i++) { 

	                fatorial = fatorial * i; // multiplica acumulando 

	            } 

	            System.out.println("O fatorial de " + n + " é: " + fatorial); 

	        } 

	        sc.close(); 

	    }
	}


