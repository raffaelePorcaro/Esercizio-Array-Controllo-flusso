package it.EsercizioDistributore.main;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

			      String[] prodotti = {"","Caffe","Acqua", "Snack", "Bibita", "Uscita"};
			      double[] prezzi = {0,1.00, 0.80, 1.50, 2.00};

			        Scanner scanner = new Scanner(System.in);

			        while(true) {
			            System.out.println("____________________________________________________________\n");
			           
			            System.out.println("Menu:");
			            System.out.println("____________________________________________________________");

			            for (int i = 1; i < prodotti.length; i++) {
			                if (i < prezzi.length) {
			                    System.out.println(i + " - " + prodotti[i] + "  "+prezzi[i] + " €" + "");
			                    
			                } else {
			                    System.out.println(i + " - " + prodotti[i]+"\n");
			                }
			            }
			            System.out.println("Seleziona un prodotto:\n");
			         
			            int scelta = scanner.nextInt();

			            if (scelta == 5) {
			                System.out.println("Arrivederci!");
			                break;
			            }

			            if (scelta >= 0 && scelta < prezzi.length) {
			                System.out.println("__________________________________________________________________");
			                
			                System.out.println("Hai scelto: " + prodotti[scelta] + " - Prezzo: €" + prezzi[scelta]);
			                System.out.println("Inserisci moneta:");
			                double moneta = scanner.nextDouble(); 

			                if (moneta >= prezzi[scelta]) {
			                	System.out.println("Erogazione in corso...");
			                    System.out.println("Hai acquistato: "+ prodotti[scelta]+ "\n" + "Prezzo: " + prezzi[scelta] + " € " + "\n" + "Importo inserito: " + moneta + " €" + "\n"+"Resto: " + (moneta - prezzi[scelta])+ "\n" + "Grazie per l'acquisto!");
			                } else {
			                    System.out.println("Credito insufficiente, Scegli un nuovo prodotto");
			                	}
			          
			           
			            }

	
			        }
			        scanner.close();
				}
			}
	





