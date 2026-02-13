import java.util.Scanner;
import troca.entity.Troca;

public class trocaInterface {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        //Metodo que pegunta o tamanho da lista
        tamanhoTroca(sc);

        //Quebra de linha
        System.out.println();

        //Objeto instciado que recebe os construtores que adicionam valor a lista
        //Deve ser colocado apos outros construtores para não haver reset da memoria ao passar por outro objeto instanciado
        Troca trocaNum = new Troca();

        //Metodo que retorna a função que pergunta ao usuario os valores a se trocar
        //E que recebe os obetos instanciados para evitar falhas e linhas desnecessarias
        perguntaNum(trocaNum, sc);

        //Metodo que exibe os valores digitados
        exibir(trocaNum);

        //Quebra de linha
        System.out.println();

        //Logica que faz a troca dos valores
        logicaTroca(trocaNum);

    }

    public static void tamanhoTroca(Scanner sc){
        System.out.println("Quantos valores você quer colocar: ");
        int tamanho = sc.nextInt();

        Troca objetoTroca = new Troca(tamanho);


    }

    public static void exibir(Troca trocaNum){
        for(int x = 0; x < trocaNum.getNumTroca().length; x++){
            System.out.println("O valor: " + trocaNum.getNumTroca()[x]);
        }
    }

    public static void perguntaNum(Troca trocaNum, Scanner sc){
        for(int x = 0; x < trocaNum.getNumTroca().length; x++) {
            System.out.println("Digite um numero: ");
            int numValor = sc.nextInt();

            trocaNum.colocarnumTroca(numValor);
        }
    }

    public static void logicaTroca(Troca trocaNum){

        for(int x = 0; x < trocaNum.getNumTroca().length; x++){

            for(int y = x; y < trocaNum.getNumTroca().length; y++){
                int troca = trocaNum.getNumTroca()[x];
                trocaNum.getNumTroca()[x] = trocaNum.getNumTroca()[y];
                trocaNum.getNumTroca()[y] = troca;
            }

            System.out.println("trocaram de posições: " + trocaNum.getNumTroca()[x]);

        }
    }
}
