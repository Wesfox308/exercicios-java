package atividades;
import java.util.Scanner;

public class exe002
{
    public static void main(String[] args)
    {
        int valor;
        Scanner entrada=new Scanner(System.in);

        System.out.print("escreva um numero");
        valor=entrada.nextInt();

        if (valor>=1 && valor<=9)
        {
            System.out.print("valor permitido");
        }
        else
        {
            System.out.print("numero negado");
        }
    }
}
