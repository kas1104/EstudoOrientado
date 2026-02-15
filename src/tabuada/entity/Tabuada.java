package tabuada.entity;

public class Tabuada {
    private int[] tabuadaLista;
    private static int contador;
    private int numUsuario;

    public Tabuada(){
        tabuadaLista = new int[11];
    }

    //Numero da tabuada que o usuario quer
    public int getNumUsuario() {
        return numUsuario;
    }

    public void setNumUsuario(int numUsuario) {
        this.numUsuario = numUsuario;
    }

    //Lista da tabuada
    public int[] getTabuadaLista() {
        return tabuadaLista;
    }

    public void adicionarTabuada(int tabuadaValor){
        tabuadaLista[contador] = tabuadaValor;
        contador++;
    }
}
