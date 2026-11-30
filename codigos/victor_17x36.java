package Victorhugomendesdosreis;

import java.util.Scanner;

public class victor_17x36 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("ALUNO: Victor Hugo Mendes dos Reis - RA: 0028082"); 

		 

	        Scanner sc = new Scanner(System.in); 

	        System.out.print("Digite um número para ver a tabuada: "); 

	        int numero = sc.nextInt(); 

	 

	        int i = 1; 

	        while (i <= 10) { 

	            System.out.println(numero + " x " + i + " = " + (numero * i)); 

	            i++; 

	        } 

	        sc.close(); 

	    } 
	}


