package metodosTemperatura.entity;

import java.util.Scanner;
import temperatura.entity.Temperatura;

public class MetodosTemperatura {

    public static void perguntaTemperatura(Temperatura temp, Scanner sc){
        System.out.println("Qual temperatura você quer fazer o calculo para 1--Celsius ou para 2--Fahrenheit? ");
        int decidir = sc.nextInt();

        System.out.println();


        Double conversao;

        switch(decidir){
            case 1:
                System.out.println("Digite quantos graus Fahrenheit está fazendo: ");
                Double grausF = sc.nextDouble();

                temp.setGrausTemperatura(grausF);

                conversao = (5 * (temp.getGrausTemperatura()-32) / 9);
                System.out.println("O valor de:  " + temp.getGrausTemperatura() + " graus Fahrenheit, em graus celsius é " + conversao);
            break;

            case 2:
                System.out.println("Digite quantos graus Celsius está fazendo: ");
                Double grausC = sc.nextDouble();

                temp.setGrausTemperatura(grausC);

                conversao =  (temp.getGrausTemperatura() * 1.8 + 32);
                System.out.println("O valor de:  " + temp.getGrausTemperatura() + " graus Celsius, em graus Fahrenheit é " + conversao);
            break;

            default:
                System.out.println("Digite um valor valido!");
                break;
        }
    }





}
