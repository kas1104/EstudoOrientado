package tempo.entity;

public class Tempo {
    private int ano;
    private int mes;
    private int dia;
    private int anoAtual;
    private int mesAtual;
    private int diaAtual;

    public Tempo(){

    }

    //Dia atual
    public void setDiaAtual(int diaAtual) {
        this.diaAtual = diaAtual;
    }

    public int getDiaAtual() {
        return diaAtual;
    }

    //Mes Atual
    public void setMesAtual(int mesAtual) {
        this.mesAtual = mesAtual;
    }

    public int getMesAtual() {
        return mesAtual;
    }

    //Ano Atual
    public void setAnoAtual(int anoAtual) {
        this.anoAtual = anoAtual;
    }

    public int getAnoAtual() {
        return anoAtual;
    }

    //Dia do nascimento
    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    //Mes de nascimento
    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    //Ano de nascimento
    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }
}
