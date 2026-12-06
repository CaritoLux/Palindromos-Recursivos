/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uthh.edd.unidad1.recursion;
import java.util.Scanner;
/**
 *
 * @author cesar 4C
 */
public class Palindromos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char sino ;
        do{
        boolean Palindromo;
        boolean valido;
        
        String Palabra = "";
        String Normalizado = "";
        
        do{
        System.out.println("Escribe una palabra:");
        Palabra = scanner.nextLine();
        
        valido = Validacion(Palabra);
        }while(valido == false);
        
        Normalizado = Normalizacion(Palabra);
        Palindromo = EsPalindromo(Normalizado, 0, Normalizado.length()-1);
        MostrarEnConsola(Palindromo, Palabra);
        System.out.println("\nQuieres escribir otra palabra? (s/n):");
        String res = scanner.nextLine().trim().toLowerCase();
        if (!res.isEmpty()) {
            sino = res.charAt(0);
        } else {
            sino = 'n';
        }
        }while(sino == 's');
    }

    public static boolean Validacion(String Palabra){
        if(Palabra == null || Palabra.isBlank()){
            return false;
        }
            return true;
    }
    
    public static String Normalizacion(String Palabra){
        Palabra = Palabra.replaceAll("\\s+", "");
        Palabra = Palabra.toLowerCase();
        return Palabra;
    }
    
    public static boolean EsPalindromo(String Normalizado, int Inicio, int Fin){
        if(Inicio >= Fin){
            return true;
        }if(Normalizado.charAt(Inicio) != Normalizado.charAt(Fin)){
            return false;
        }
        return EsPalindromo(Normalizado, Inicio + 1, Fin - 1);
    }
    
    public static void MostrarEnConsola(boolean Palindromo, String Palabra){
        if (Palindromo == false){
            System.out.println("La palabra "+Palabra.trim()+" no es Palindroma\n");
        }else{
        System.out.println("La palabra "+Palabra.trim()+ " si es Palindroma\n");
        }
    }
}
