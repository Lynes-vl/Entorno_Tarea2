package Saludo;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Introduce el nombre del usuario: ");
		String nombre = sc.nextLine();
		System.out.println("Hola, " + nombre);
		sc.close();

	}

}
