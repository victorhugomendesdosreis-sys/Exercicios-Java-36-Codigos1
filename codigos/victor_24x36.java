package Victorhugomendesdosreis;

import java.util.Scanner;

public class victor_24x36 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  System.out.println("ALUNO: Victor Hugo Mendes dos Reis - RA: 0028082"); 

		  

	        Scanner sc = new Scanner(System.in); 

	        int numero; 

	 

	        do { 

	            System.out.print("Digite um número positivo: "); 

	            numero = sc.nextInt(); 

	            if (numero <= 0) { 

	                System.out.println("Valor inválido! O número deve ser positivo."); 

	            } 

	        } while (numero <= 0); // repete enquanto o valor for inválido 

	 

	        System.out.println("Número válido digitado: " + numero); 

	        sc.close(); 

	    } 
	}


