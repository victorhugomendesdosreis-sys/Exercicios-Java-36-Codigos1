package Victorhugomendesdosreis;

import java.util.Scanner;

public class victor_23x36 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("ALUNO: Victor Hugo Mendes dos Reis - RA: 0028082"); 

		 

	        Scanner sc = new Scanner(System.in); 

	        int opcao; 

	 

	        do { 

	            System.out.println("===== MENU ====="); 

	            System.out.println("1 - Cadastrar"); 

	            System.out.println("2 - Consultar"); 

	            System.out.println("3 - Sair"); 

	            System.out.print("Escolha uma opção: "); 

	            opcao = sc.nextInt(); 

	 

	            switch (opcao) { 

	                case 1: 

	                    System.out.println("Opção CADASTRAR selecionada."); 

	                    break; 

	                case 2: 

	                    System.out.println("Opção CONSULTAR selecionada."); 

	                    break; 

	                case 3: 

	                    System.out.println("Saindo do sistema..."); 

	                    break; 

	                default: 

	                    System.out.println("Opção inválida!"); 

	            } 

	        } while (opcao != 3); // repete até escolher sair 

	        sc.close(); 

	    } 
	}


