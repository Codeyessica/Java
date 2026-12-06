package Ejercicios;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner ent = new Scanner(System.in);
		final double PESETAS_POR_EURO = 166.386;
	
	// 1) Euros -> pesetas
	System.out.println("Introduce una cantidad en euros:");
	double euros = ent.nextDouble();
	double pesetasResultado = euros * PESETAS_POR_EURO;
	System.out.println(euros + " euros son " + pesetasResultado + " pesetas");

	// 2) Pesetas -> euros
	System.out.println("Introduce una cantidad en pesetas: ")
	double pesetas = ent.nextDouble();
	double eurosResultado = pesetas / PESETAS_POR_EURO;
	System.out.println(pesetas + "pesentas son " eurosResultado + " euros")

		
		
		
		ent.close();
	}

}
