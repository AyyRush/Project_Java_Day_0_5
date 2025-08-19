// da caricare su github <---

package com.giambrone.project_java_1_5;

import java.util.*;

public class Main {

	static Scanner t = new Scanner(System.in);
	
	public static void main(String[] args) {

		inserimento();
		
	}
	
	private static void inserimento() {
		int n = 0;
		float somma = 0;
		
		
		System.out.println("Quanti libri vuoi inserire: ");
		n = t.nextInt();
		
		
		String[][] libri = new String[n][n];
		float[] prezzi = new float [n];
		
		for (int i = 0; i < libri.length; i++) {

			
				System.out.println("Inserisci l'autore: ");
		        libri[i][0] = t.next();
		        
		        System.out.println("Inserisci il titolo: ");
		        libri[i][1] = t.next();
		        
		        System.out.println("Inserisci il prezzo: ");
		        prezzi[i] = t.nextFloat();	
		        
		}
		
		
		
		for (int i = 0; i < libri.length; i++) {
			
			somma += prezzi[i];
			
		}
		
		somma = somma * 4 / 100;
		
		stampa(libri, prezzi, somma);
		
	}
	
	private static void stampa(String[][] libri, float[] prezzi, float somma) {
		
		for (int i = 0; i < libri.length; i++) {
			
			System.out.println("Autore: " + libri[i][0]);
			
			System.out.println("Titolo: " + libri[i][1]);
			
			System.out.println("Prezzo: " + prezzi[i]);
			
		}
		
		System.out.println("Somma tot: " + somma);
		
	}
	
}
