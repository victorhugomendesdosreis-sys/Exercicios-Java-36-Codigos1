package Victorhugomendesdosreis;

public class victor_33x36 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.println("ALUNO: Victor Hugo Mendes dos Reis - RA: 0028082"); 

		 

	        double[] notas = {7.5, 8.0, 6.5, 9.0, 5.5, 10.0}; 

	        double soma = 0; 

	 

	        for (int i = 0; i < notas.length; i++) { 

	            soma += notas[i]; // acumula as notas 

	        } 

	        double media = soma / notas.length; 

	 

	        System.out.printf("A média das notas é: %.2f%n", media); 

	    } 
	}


