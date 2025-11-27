/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.nota_maior_nota;

/**
 *
 * @author Gabriel Maganha
 */import java.util.Scanner;
public class Nota_Maior_Nota {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String alunos[] = new String[3];
        int notas[] = new int [3];
        String nomeDoMelhorAluno = " ";
        double maiorNota = 0;
        System.out.println("---CADASTRO---");
        for(int i=0;i<3;i++){
            System.out.println("Nome:" +(i+1)+ " ");
            alunos[i] = scanner.next();
            System.out.println("Notas:" +(i+1)+ " ");
            notas[i] = scanner.nextInt();
        
       
            if (notas[i] >maiorNota){
               maiorNota = notas[i];
               nomeDoMelhorAluno = alunos[i];
            }
        }
        System.out.println("NOMES E NOTAS");
        for(int i=0;i<3;i++){
            System.out.println("------------------");
            System.out.println("Alunos :"+alunos[i]+ "\t|" +notas[i]+" :" );
        }
            System.out.println("PARABENS PARA O MELHOR ALUNO " + nomeDoMelhorAluno);
        scanner.close();
    }
}
