package com.example.tp;

public class Calculator {
	public static int addition(int ...valeurs ) {
		int total = 0;
		 for (int v : valeurs) {
		        total += v;
		    }
		 return total;
	}
	public static int multiplication(int ...valeurs) {
		int total = 0;
		 for (int v : valeurs) {
		        total *= v;
		    }
		 return total;
	}
	public static double moyenne(int... valeurs) {
	    int total = 0;
	    for (int v : valeurs) {
	        total += v;
	    }
	    return (double) total / valeurs.length;
	}
	public static int maximum(int... valeurs) {
	    int max = valeurs[0];
	    for (int v : valeurs) {
	        if (v > max) {
	            max = v;
	        }
	    }
	    return max;
	}
	public static double div(double a1,double a2) {
		 try {
			 return a1/a2;
		 }catch (ArithmeticException e) {
		        System.out.println("Erreur : division par zéro !");
		        return 0;}
		
	}
}
