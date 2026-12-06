package Ejercicios;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {

		Scanner ent = new Scanner (System.in);
		//Solicitamos los datos
	System.out.println("Introduce tu nombre:");
	String nombre = ent.nextLine();
	System.out.println("Introduce tus apellidos:");
	String apellidos = ent.nextLine();
	System.out.println("Introduce tu edad:");
	int edad = ent.nextInt();
	ent.nextLine(); //limpia el salto de línea que deja nextInt() 
	System.out.println("Introduce tu dirección:");
	String direccion=ent.nextLine();
	System.out.println("Introduce tu altura:");
	double altura = ent.nextDouble();
	ent.nextLine(); //limpia el salto de línea que deja nextDouble() 
	System.out.println("Introduce tu peso:");
	double peso = ent.nextDouble();
	ent.nextLine();

	//Mostrar resultados
	System.out.println("Nombre: " + nombre);
	System.out.println("Apellidos: " + apellidos);
	System.out.println("Edad: "  + edad + " " + "años");
	System.out.println("Dirección: " + direccion);
	System.out.println("Altura: " + altura + "m");
	System.out.println("Peso: "+ peso + "kg");
	ent.close();//Cerrar el Scanner
	
	}

}
