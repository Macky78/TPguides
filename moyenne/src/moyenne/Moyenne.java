/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package moyenne;

import java.util.Scanner;

/**
 *
 * @author abuca
 */
public class Moyenne {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Note1 : ");
        double n1 = sc.nextDouble();
        
        System.out.print("Note2 : ");
        double n2 = sc.nextDouble();
        
        double moyenne = (n1 + n2) /2;
        System.out.println("Moyenne : " + moyenne);
        
        if(moyenne >= 10) {
            System.out.println("Résultat : validé");
                }else{
            System.out.println("Résultat : à revoir");
        }
        sc.close();
    }
    
}
