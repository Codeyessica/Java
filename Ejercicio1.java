package Ejercicios;

import java.util.Scanner;

public class Ejercicio1 {
	public static void main(String[] args) {
		Scanner ent = new Scanner (System.in);
		System.out.println("Introduce tu nombre:");
		String nombre=ent.nextLine();
		System.out.println("Introduce tus apellidos:");
		String apellidos=ent.nextLine();
		System.out.println("Introduce tu fecha de nacimiento (dd/mm/aaaa):");
		String fechanacimiento=ent.nextLine();
		System.out.println("Introduce tu salario bruto:");
		double salario =ent.nextDouble();
		ent.nextLine();
		System.out.println("Introduce los años trabajando en la empresa:");
		int anios=ent.nextInt();
		ent.nextLine();
		
		//Calculos
		double salarioNeto = salario - (salario*0.15);
		double aumento = salarioNeto * 0.02 * anios;
		double salarioTotal= salarioNeto + aumento;
		
		//Mostrar resultados
		System.out.println("Estimad@ " + nombre +" " + apellidos + ",su salario bruto es " + salario
				+ ", teniendo en cuenta un IRPF del 15% su salario neto es " + salarioNeto + ".");
		System.out.println("Debido a sus " + anios + " años trabajando en la empresa su salario se incrementará en un 2% por cada año.");
		System.out.println("El aumento es de " + aumento + " y el salario total es " + salarioTotal + ".");

		ent.close();
			
		
	}

}
