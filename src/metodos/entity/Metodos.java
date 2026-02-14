package metodos.entity;
import triangulo.entity.Triangulo;

import java.util.Objects;
import java.util.Scanner;

public class Metodos {

    //Lado 1
    public static void lado1(Triangulo ladosTriangulo, Scanner sc){

        System.out.println("Digite o valor do lado 1: ");
        Double lado1 = sc.nextDouble();

        ladosTriangulo.setLado1(lado1);
    }

    //Lado 2
    public static void lado2(Triangulo ladosTriangulo, Scanner sc){

        System.out.println("Digite o valor do lado 2: ");
        Double lado2 = sc.nextDouble();

        ladosTriangulo.setLado2(lado2);
    }

    //Lado 3
    public static void lado3(Triangulo ladosTriangulo, Scanner sc){

        System.out.println("Digite o valor do lado 3: ");
        Double lado3 = sc.nextDouble();

        ladosTriangulo.setLado3(lado3);
    }

    //Logica
    public static void logicaTriangulo(Triangulo ladosTriangulo){

        if((ladosTriangulo.getLado1().equals(ladosTriangulo.getLado2()) && (ladosTriangulo.getLado1().equals(ladosTriangulo.getLado3())) )){
            System.out.println("O triangulo é equilatero, os valores dos lados são iguais, " + " lado 1: " + ladosTriangulo.getLado1() + " lado 2: " + ladosTriangulo.getLado2() + " lado 3: " + ladosTriangulo.getLado3());
        }
        else if(!Objects.equals(ladosTriangulo.getLado1(), ladosTriangulo.getLado2()) && !Objects.equals(ladosTriangulo.getLado1(), ladosTriangulo.getLado3())){
            System.out.println("O triangulo é escaleno, os valores dos lados são diferentes, " + " lado 1: " +  ladosTriangulo.getLado1() + " lado 2: " + ladosTriangulo.getLado2() + " lado 3: " + ladosTriangulo.getLado3());
        }
        else{
            System.out.println("O triangulo é isoceles, somente dois valores dos lados são iguais e um é diferente,  " + " lado 1: " +ladosTriangulo.getLado1() + ", lado 2: " + ladosTriangulo.getLado2() + ", lado 3: " + ladosTriangulo.getLado3());
        }

    }

}
