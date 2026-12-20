package atividades;
import java.util.Scanner;
public class exe001
{
    public static void main(String[]args)
    {
        int n1,n2,res;
        Scanner entrada= new Scanner(System.in);

        System.out.print("escreva um numero:");
        n1=entrada.nextInt();
        System.out.print("escreva um outro numero:");
        n2=entrada.nextInt();
        if (n1>n2)
        {
            res=n1-n2;
        }
        else if (n1==n2)
        {
            res=n1-n2;
        }
        else
        {
            res=n2-n1;
        }
        System.out.println("difereça: "+res);
    }
}