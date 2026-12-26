package com.example;

public class App {
    public static void main(String[] args) {
        // Bug : division par zéro
        int x = 10;
        int y = 0;
        int z = x / y;
        System.out.println(z);

        // Vulnérabilité : mot de passe en clair (exemple pédagogique fictif)
        String password = "admin123";
        System.out.println(password);

        // Code smell : trop de variables non utilisées
        int a = 1;
        int b = 2;
        int c = 3;
        int d = 4;
        int e = 5;
        int f = 6;
        int g = 7;
        int h = 8;
        int i = 9;
        int j = 10;
        System.out.println("Fin");
    }
}
