/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.o_caixa_supermecado;

/**
 *
 * @author Gabriel Maganha
 */import java.util.Scanner;
public class O_caixa_supermecado {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String nomes[] = new String[5];
        double precos[] = new double[5];
        
        System.out.println("Cadastre 5 produtos");
        for(int i=0;i<5;i++){
            System.out.println("Nome:");
           nomes[i] = scanner.nextLine();
        }
        for(int i=0;i<5;i++){
            System.out.println("Precos:");
            precos[i] = scanner.nextDouble();
        }
        System.out.println("\n Nota fiscal");
        
        System.out.println("PRODUTO\t\tPREÇOS");
        for(int i=0;i<5;i++){
            System.out.println(nomes[i]+ "\tR$" + precos[i]);
        }
        scanner.close();
    }
}
