package Teste12;

//Biblioteca Scanner para usuario o progrma receber os valores do usuario
import java.util.Scanner;

//Conexão com a classe que para receber os valores e atributos para serem utilizados
import classeTeste12.entity.Classe12;

public class Atv12 {
    public static void main(String[] args){

        //Objetos instaciando para serem utilizados na classe principal
        Scanner sc = new Scanner(System.in);
        Classe12 valorProduto = new Classe12();

        //Mensagem perguntado ao usuario o valor do produto a ser calculado
        System.out.println("Digite o valor do Produto que você quer pagar: ");
        Classe12.valor = sc.nextDouble();

        System.out.println();

        //Metodo que puxa a função que irá exercer toda a logica do programa
        formaDepagamento();

        //Metodo que puxa a função que pergunta a o usuario se ele quer fazer outra operação
        voltar();

        sc.close();

    }


    //Função que exerce toda a logica de programação
    public static void formaDepagamento(){
        Scanner sc = new Scanner(System.in);

        //Objeto instanciado para receber os mesmo atributos e funções da Classe12
        Classe12 valorProduto = new Classe12();

        //Mensagens que pergunta ao usuario qual forma de pagamento ele quer fazer
        System.out.println("Qual a forma de pagamento que você quer escolher:" );
        System.out.println("1--A vista em dinheiro ou Pix");
        System.out.println("2--A vista no cartão de Credito");
        System.out.println("3--Parcelado no cartão em duas vezes");
        System.out.println("4--Parcelado no cartão três vezes ou mais");
        valorProduto.Decidir = sc.nextInt();

        //Estrutura de condição que recebe o objeto instaciado com o atributo formaDepagameto que será lido e para definir o tipo de pagamento que será realizado
        switch (valorProduto.Decidir){
            case 1:
                System.out.println("O valor: " + Classe12.valor + ", vai receber 15% de desconto e vai ficar no valor de " + ( Classe12.valor -(Classe12.valor  * 0.15)));
                break;

            case 2:
                System.out.println("O valor: " + Classe12.valor + ", vai receber 10% de desconto e vai ficar no valor de " + ( Classe12.valor -(Classe12.valor  * 0.10)));
                break;

            case 3:
                System.out.println("O valor não irá ter desconto e ficara no valor: " + Classe12.valor + ", e dividido em duas vezes vai ficar duas parcelas de " + (Classe12.valor / 2));
                break;

            case 4:
                System.out.println("Quantas parcelas você quer dividir a compra? ");
                valorProduto.parcelas= sc.nextInt();

                System.out.println("\nO valor terá um acrescimo de 10% e ficara no valor: " + (Classe12.valor + (Classe12.valor * 0.10)) + ", e o valor das parcelas é: " + (Classe12.valor / valorProduto.parcelas));
                break;

            default:
                System.out.println("Digite um valor valido!!");
                formaDepagamento();
            break;
        }


    }

    //Função que pergunta ao usuario se ele quer realizar outra operação
    public static void voltar(){
        Scanner sc = new Scanner(System.in);
        Classe12 valorProduto = new Classe12();

        System.out.println("Deseja fazer outra operação? 1--Sim ou 2--Não");
        valorProduto.Decidir = sc.nextInt();

        switch(valorProduto.Decidir) {
            case 1:
                main(new String[0]);
                break;
            case 2:
                System.out.println("O programa encerra aqui");
                break;
            default:
                System.out.println("Digite um valor valido! \n");
                voltar();
                break;
        }
    }

}
