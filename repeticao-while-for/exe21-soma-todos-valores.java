package atividades;
import java.util.Scanner;
public class exe21
{
    public static void main(String[] args)
    {
       Scanner entrada= new Scanner(System.in);
       int soma=0,numero;

       for (int i=0;i<10;i++)
       {
           System.out.print("escreva um numero: ");
           numero= entrada.nextInt();
           soma+=numero;
       }
       System.out.print("a soma de todos os valores dados sera de : "+soma);
    }
}
