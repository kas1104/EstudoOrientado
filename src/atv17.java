import java.util.Scanner;
import metodosTemperatura.entity.MetodosTemperatura;
import temperatura.entity.Temperatura;

public class atv17 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Temperatura temp = new Temperatura();
        MetodosTemperatura metodoTemp = new MetodosTemperatura();

        metodoTemp.perguntaTemperatura(temp, sc);
    }
}
