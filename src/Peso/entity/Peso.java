package Peso.entity;

public class Peso {
    private String nome;
    private Double peso;


    public Peso(){

    }

    //Definir o nome do usuario
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    //Definir o peso do usuario

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso){
        this.peso = peso;
    }
}
