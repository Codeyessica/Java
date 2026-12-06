package Ejercicios;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner ent = new Scanner (System.in);
		System.out.println("Nombre del equipo:");
		String nombreEquipo = ent.nextLine();
		System.out.println("Año de fundación:");
		int año = ent.nextInt();
		ent.nextLine();
		System.out.println("Nombre del estadio:");
		String nombreEstadio = ent.nextLine();
		System.out.println("Nombre del capitán:");
		String nombreCapitan = ent.nextLine();
		
		//Resultados
		System.out.println("****************************************************************");
		System.out.println("*******Nombre del equipo: " + nombreEquipo + " ************************");
		System.out.println("*******Fundado en: " + año + " ***************************************");
		System.out.println ("*******Estadio: " + nombreEstadio + " ****************************************");
		System.out.println ("*******Capitán: " + nombreCapitan + " ****************************************");
		
		ent.close();
		
		 
		

	}

}
