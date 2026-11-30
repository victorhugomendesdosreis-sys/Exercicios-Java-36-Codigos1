package Victorhugomendesdosreis;

import java.util.Scanner;

public class victor_28x36 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("ALUNO: Victor Hugo Mendes dos Reis - RA: 0028082"); 

		 

	        Scanner sc = new Scanner(System.in); 

	        System.out.print("Digite um número para ver a tabuada: "); 

	        int numero = sc.nextInt(); 

	 

	        for (int i = 1; i <= 10; i++) { 

	            System.out.println(numero + " x " + i + " = " + (numero * i)); 

	        } 

	        sc.close(); 

	    }
	}


