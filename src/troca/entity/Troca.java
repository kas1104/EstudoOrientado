package troca.entity;

public class Troca {
    //Atributos da classe troca
    private static int tamanhoTroca;
    private int[] numTroca;
    private static int contadorNum;

    //Construtor que define o tamanho das listas
    public Troca(int tamanhoTroca){
        Troca.tamanhoTroca = tamanhoTroca;
    }

    //Construtor que instancia os valores das listas e realiza os demais procedimentos
    public Troca(){
        numTroca = new int[tamanhoTroca];
    }


    //Adicionar elementos na lista
    public int[] getNumTroca() {
        return numTroca;
    }

    public void colocarnumTroca(int numValor) {
        numTroca[contadorNum] = numValor;
        contadorNum++;
    }
}
