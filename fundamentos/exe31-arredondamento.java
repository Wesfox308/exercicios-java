package atividades;
import java.util.Scanner;
public class exe31
{
    public static void main(String[] args)
    {
        Scanner entrada=new Scanner(System.in);
        double number;
        int casas;
        String formato;

        System.out.print("Escreva um numero real, ou seja, virgula: ");
        number= entrada.nextDouble();

        System.out.print("digite um valor que vai ser o numero de casas depois da virgula: ");
        casas= entrada.nextInt();

        formato="%."+casas+"f\n";
        System.out.printf(formato,number);
    }
}
