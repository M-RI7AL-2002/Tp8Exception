package com.example.tp;

public class User {
	private String nom;
    private int age;
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public User(String nom, int age) {
		super();
		this.nom = nom;
		this.age = age;
	}
	public void validate() throws InvalidUserException {

        if (age < 18) {
            throw new InvalidUserException("🚫 L'utilisateur doit avoir au moins 18 ");
        }
    }


}
