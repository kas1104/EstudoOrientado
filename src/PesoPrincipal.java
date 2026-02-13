import Peso.entity.Peso;
import java.util.Scanner;

public class PesoPrincipal {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Peso pesoUsuario = new Peso();

        //Nome do usuario
        nomeUsuario(pesoUsuario, sc);

        //Quebra de linha
        System.out.println();

        //Peso do usuario
        pesoUsuario(pesoUsuario, sc);

        //Quebra de linha
        System.out.println();

        //Logica de peso
        logicaCalculo(pesoUsuario);

    }

    public static void nomeUsuario(Peso pesoUsuario, Scanner sc){

        //Nome do usuario
        System.out.println("Digite o seu nome: ");
        String nome = sc.nextLine();

        pesoUsuario.setNome(nome);

    }

    public static void pesoUsuario(Peso pesoUsuario, Scanner sc){

        //Peso do usuario
        System.out.println("Digite o seu Peso: ");
        Double peso = sc.nextDouble();

        pesoUsuario.setPeso(peso);

    }

    public static void logicaCalculo(Peso pesoUsuario){
        if(pesoUsuario.getPeso() < 50){
            System.out.println("O usuario " + pesoUsuario.getNome() + " é menor de idade e seu peso é: " + pesoUsuario.getPeso());
        }
        else if(pesoUsuario.getPeso() > 50){
            System.out.println("O usuario " + pesoUsuario.getNome() + " é maior de idade e seu peso é: " + pesoUsuario.getPeso());
        }
    }
}
