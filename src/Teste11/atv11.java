package Teste11;

import classeTeste11.entity.Classe11;
import java.util.Scanner;

public class atv11 {
    public static void main(String[] args){
        Double[] listaNota = new Double[4];

        receberNotas(listaNota);

        System.out.println();

        exibirAluno(listaNota);

        System.out.println();

        perguntar();
 }

 private static void perguntar(){
        Scanner sc = new Scanner(System.in);

     System.out.println("Quer fazer outra operação? 1--Sim ou 2--Não");
     int numDecide = sc.nextInt();

     switch(numDecide){
         case 1:
             main(new String[0]);
             break;
         case 2:
             System.out.println("O programa encerra aqui");
             break;
         default:
             System.out.println("Digite um valor valido!");
             perguntar();
             break;
     }
 }

 public static void receberNotas(Double[] listaNota){
        Scanner sc = new Scanner(System.in);
        Classe11 notaAluno = new Classe11();

     for(int x = 0; x < 4; x++){
         System.out.println("Digite o valor da nota " + (x + 1) + ":");
         notaAluno.nota = sc.nextDouble();
         listaNota[x] = notaAluno.nota;
     }
 }

 public static void exibirAluno(Double[] listaNota){

 Classe11 notaAluno = new Classe11();
     for(int x = 0; x < listaNota.length; x++){
         if(listaNota[x] < 0 || listaNota[x] > 10){
             System.out.println("Digite valores validos!");
             main(new String[0]);
         }
         else {
             notaAluno.media = (listaNota[0] + listaNota[1] + listaNota[2] + listaNota[3]) / 4;

             if (notaAluno.media >= 7) {
                 System.out.println("O aluno foi aprovado!! sua nota foi de: " + notaAluno.media);

                 break;
             } else {
                 System.out.println("O aluno está reprovado!!sua nota foi de: " + notaAluno.media);
                 break;
             }
         }
     }
 }
}
