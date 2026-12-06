package Ejercicios;

public class Ejercicio4 {
		public enum Tamanio { PEQUENA, MEDIANA, GRANDE, EXTRA_GRANDE} ;
		public static void main(String[] args) {
			Tamanio Tamanio1 = Tamanio.PEQUENA;
			Tamanio Tamanio2 = Tamanio.MEDIANA;
			Tamanio Tamanio3 = Tamanio.GRANDE;
			Tamanio Tamanio4 = Tamanio.EXTRA_GRANDE;
			
			// Mostrar resultados
			System.out.println("La primera talla es de tamaño " + Tamanio1);
			System.out.println("La segunda talla es de tamaño " + Tamanio2);
			System.out.println("La tercera talla es de tamaño " + Tamanio3);
			System.out.println("La cuarta talla es de tamaño " + Tamanio4);
		}
	

}
