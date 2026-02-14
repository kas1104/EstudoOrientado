package triangulo.entity;

public class Triangulo {

    private Double lado1;
    private Double lado2;
    private Double lado3;

    public Triangulo(){

    }

    //Lado 1
    public void setLado1(Double lado1) {
        this.lado1 = lado1;
    }

    public Double getLado1() {
        return lado1;
    }

    //Lado 2
    public void setLado2(Double lado2) {
        this.lado2 = lado2;
    }

    public Double getLado2() {
        return lado2;
    }

    //Lado 3
    public void setLado3(Double lado3) {
        this.lado3 = lado3;
    }

    public Double getLado3() {
        return lado3;
    }
}
