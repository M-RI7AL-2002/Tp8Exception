package com.example.tp;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReadFiles {
 
	
	public List<Integer> readNumbers(String path){
		List<Integer> num = new ArrayList<>();
		    try (BufferedReader br = new BufferedReader(new FileReader(path))) {
		        String ligne;
		        while ((ligne = br.readLine()) != null) {
		            num.add(Integer.parseInt(ligne.trim()));
		        }
		    } catch (FileNotFoundException e) {
		        System.err.println("Fichier introuvable : " + path);
		    } catch (IOException e) {
		        System.err.println("Erreur lecture : " + e.getMessage());
		    }
		    return num;
		}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
