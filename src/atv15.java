import java.util.Scanner;
import tempo.entity.Tempo;

public class atv15 {
    public static void main(String[] args){
        Tempo usuarioTempo = new Tempo();
        Scanner sc = new Scanner(System.in);

        perguntaNascimento(usuarioTempo, sc);

        System.out.println();

        perguntaAtual(usuarioTempo, sc);

        System.out.println();

        logicaTempo(usuarioTempo, sc);
    }

    public static void logicaTempo(Tempo usuarioTempo, Scanner sc){
        System.out.println("Quantos anos você viveu foi: " + (usuarioTempo.getAnoAtual() - usuarioTempo.getAno() - 1));

        System.out.println();

        if(usuarioTempo.getMesAtual() < usuarioTempo.getMes()){
            System.out.println("Quantos meses você viveu foi: " + ((usuarioTempo.getMesAtual() + 12) - usuarioTempo.getMes()));
        }
        else if(usuarioTempo.getMesAtual() > usuarioTempo.getMes()){
            System.out.println("Quantos meses você viveu foi:" + ((usuarioTempo.getMesAtual() - 12) - usuarioTempo.getMes()));
        }

        System.out.println();

        if(usuarioTempo.getDiaAtual() > usuarioTempo.getDia()) {
            System.out.println("Quantos dias você viveu é: " + (usuarioTempo.getDiaAtual() - usuarioTempo.getDia()));
        }
        else if(usuarioTempo.getDiaAtual() < usuarioTempo.getDia()) {
            System.out.println("Quantos dias você viveu é: " + (usuarioTempo.getDia() - usuarioTempo.getDiaAtual()));
        }
    }

    public static void perguntaAtual(Tempo usuarioTempo, Scanner sc){
        System.out.println("Digite o ano atual: ");
        int anoAtual = sc.nextInt();

        usuarioTempo.setAnoAtual(anoAtual);

        System.out.println();

        System.out.println("Digite o mes atual: ");
        int mesAtual = sc.nextInt();

        usuarioTempo.setMesAtual(mesAtual);

        System.out.println();

        System.out.println("Digite o Dia Atual: ");
        int diaAtual = sc.nextInt();

        usuarioTempo.setDiaAtual(diaAtual);
    }

    public static void perguntaNascimento(Tempo usuarioTempo, Scanner sc){

        System.out.println("Digite o ano que nasceu: ");
        int ano = sc.nextInt();

        usuarioTempo.setAno(ano);

        System.out.println();

        System.out.println("Digite o mês em que nasceu: ");
        int mes = sc.nextInt();

        usuarioTempo.setMes(mes);

        System.out.println();

        System.out.println("Digite o dia em que nasceu: ");
        int dia = sc.nextInt();

        usuarioTempo.setDia(dia);

    }
}
