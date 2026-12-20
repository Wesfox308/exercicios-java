package atividades;
import java.util.Scanner;
public class exe19
{
    public static void main(String[] args)
    {
        Scanner entrada = new Scanner(System.in);
        int ano, mes, dia;
        String nomeMes = "";

        System.out.print("dia: ");
        dia = entrada.nextInt();
        System.out.print("mes: ");
        mes = entrada.nextInt();

        while (mes < 1 || mes > 12)
        {
            System.out.println("mes invalido");
            System.out.print("mes: ");
            mes = entrada.nextInt();
        }

        System.out.print("ano: ");
        ano = entrada.nextInt();

        switch (mes)
        {
            case 1:
                nomeMes = "janeiro";
                break;
            case 2:
                nomeMes = "fevereiro";
                break;
            case 3:
                nomeMes = "marco";
                break;
            case 4:
                nomeMes = "abril";
                break;
            case 5:
                nomeMes = "maio";
                break;
            case 6:
                nomeMes = "junho";
                break;
            case 7:
                nomeMes = "julho";
                break;
            case 8:
                nomeMes = "agosto";
                break;
            case 9:
                nomeMes = "setembro";
                break;
            case 10:
                nomeMes = "outubro";
                break;
            case 11:
                nomeMes = "novembro";
                break;
            case 12:
                nomeMes = "dezembro";
                break;
        }

        System.out.print(dia + " de " + nomeMes + " de " + ano);
    }
}
