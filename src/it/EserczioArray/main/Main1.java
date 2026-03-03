package it.EserczioArray.main;

import java.util.Scanner;

public class Main1 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

		int [] array = new int [5];
		System.out.println("Inserisi la prima posizione 0 dell array");
		array[0] = scanner.nextInt();
		
		int massimo = array[0];
		int minimo = array[0];
		
		for (int i = 1; i < array.length; i++) {
			System.out.println("Inserici il valore della posizione " + i + " dell'array");
			array[i] = scanner.nextInt();
			
			if(array[i] > massimo) {
				massimo = array[i];
			}
			 if(array[i] < minimo) {
				 minimo = array[i];
				}

		}
		
		System.out.println("__________________________________________");
		System.out.println("Il valore massimo dell'array è:" + massimo);
		System.out.println("Il valore minimo dell'array è:"  + minimo);
		
		scanner.close();

		}
	}

