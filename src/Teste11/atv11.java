package Teste11;

//Conexão com a classe que para receber os valores e atributos para serem utilizados
import classeTeste11.entity.Classe11;

//Biblioteca Scanner
import java.util.Scanner;

public class atv11 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //Vetor(lista) que ira receber valores doubles para as notas dos usuarios
        Double[] listaNota = new Double[4];

        //Metodo que puxa a função que recebe e atribui o valor das notas na lista
        receberNotas(listaNota);

        //Quebra de linha
        System.out.println();

        //Metodo que puxa a função que exibe a media das notas dos alunos e mostra se foi aprovado ou não
        exibirAluno(listaNota);

        //Quebra de linha
        System.out.println();

        //Metodo que puxa a função que pergunta ao usuario se quer realizar outra operação
        perguntar();

        sc.close();
 }

 //Função que pergunta ao usuario se quer realizar outra operação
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

        //Estrutura de repetição que atribui o valor da nota a posição da lista
     for(int x = 0; x < 4; x++){
         System.out.println("Digite o valor da nota " + (x + 1) + ":");
         notaAluno.nota = sc.nextDouble();
         listaNota[x] = notaAluno.nota;
     }
 }

 //Função que exibe a media das notas dos alunos e mostra se foi aprovado ou não
 public static void exibirAluno(Double[] listaNota){

 Classe11 notaAluno = new Classe11();

 //Estrutura de Repetição que que recebe os valores da lista
     for(int x = 0; x < listaNota.length; x++){
         //Estrutura Condicional que verifica se o valores digitados são maiores que 0 e são menores que 10 senão digite tudo novamente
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
