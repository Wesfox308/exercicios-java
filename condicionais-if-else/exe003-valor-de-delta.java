package atividades;
import java.util.Scanner;

public class exe003
{
    public static void main(String[] args)
    {
        Scanner entrada=new Scanner(System.in);
        double a,b,c,delta;

        System.out.print("escreva o numero a: ");
        a= entrada.nextDouble();
        System.out.print("escreva o numero b: ");
        b= entrada.nextDouble();
        System.out.print("escreva o numero c :");
        c=entrada.nextDouble();

        delta=b*b-4*a*c;

        if (delta<0)
        {
            System.out.print("a equação nao possui raizes reais");
        }
        else if (delta>0)
        {
            System.out.print("a equação em questão pssui duas raizes reais");
        }
        else
        {
            System.out.print("possui uma unica raiz real");
        }


    }

}
