import java.sql.SQLOutput;
import java.util.Scanner;
import tabuada.entity.Tabuada;

public class atv19 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Tabuada tabuada = new Tabuada();

        System.out.println("Digite qual tabuada você quer calcular: ");
        int numT = sc.nextInt();

        tabuada.setNumUsuario(numT);

        logica(tabuada);

       exibir(tabuada);
    }

    public static void logica(Tabuada tabuada){
        for(int x = 0; x < tabuada.getTabuadaLista().length; x++){
            int calculo = (x * tabuada.getNumUsuario());

            tabuada.adicionarTabuada(calculo);
        }
    }

    public static void exibir(Tabuada tabuada){
        System.out.println("A tabuada de " + tabuada.getNumUsuario() + " é: ");
        for(int x = 0; x < tabuada.getTabuadaLista().length; x++){
            System.out.println(tabuada.getNumUsuario() + " X " + x + " = " + tabuada.getTabuadaLista()[x]);
        }
    }
}
