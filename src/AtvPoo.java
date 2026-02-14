import metodos.entity.Metodos;
import triangulo.entity.Triangulo;

import java.util.Scanner;


public class AtvPoo {
    public static void main(String[] args){
        Triangulo ladosTriangulo = new Triangulo();
        Scanner sc = new Scanner(System.in);
        Metodos ladosMetodos = new Metodos();

        ladosMetodos.lado1(ladosTriangulo, sc);

        //
        System.out.println();
        //

        ladosMetodos.lado2(ladosTriangulo, sc);

        //
        System.out.println();
        //

        ladosMetodos.lado3(ladosTriangulo, sc);

        //
        System.out.println();
        //

        ladosMetodos.logicaTriangulo(ladosTriangulo);

        sc.close();
    }


}
