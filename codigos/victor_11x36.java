package Victorhugomendesdosreis;

import java.util.Scanner;

public class victor_11x36 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  System.out.println("ALUNO: Victor Hugo Mendes dos Reis - RA: 0028082"); 

		  

	        Scanner sc = new Scanner(System.in); 

	 

	        System.out.print("Digite o primeiro número: "); 

	        double n1 = sc.nextDouble(); 

	        System.out.print("Digite o segundo número: "); 

	        double n2 = sc.nextDouble(); 

	        System.out.print("Escolha a operação (+, -, *, /): "); 

	        char operacao = sc.next().charAt(0); // lê apenas o primeiro caractere 

	 

	        switch (operacao) { 

	            case '+': 

	                System.out.println("Resultado: " + (n1 + n2)); 

	                break; 

	            case '-': 

	                System.out.println("Resultado: " + (n1 - n2)); 

	                break; 

	            case '*': 

	                System.out.println("Resultado: " + (n1 * n2)); 

	                break; 

	            case '/': 

	                if (n2 != 0) { 

	                    System.out.println("Resultado: " + (n1 / n2)); 

	                } else { 

	                    System.out.println("Erro: divisão por zero!"); 

	                } 

	                break; 

	            default: 

	                System.out.println("Operação inválida!"); 

	        } 

	        sc.close(); 

	    }
	}


