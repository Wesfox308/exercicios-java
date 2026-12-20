package atividades;
import java.util.Scanner;
public class exe12
{
    public static void main(String[] args)
    {
        Scanner entrada=new Scanner(System.in);
        int n,soma=0,somaquadrados=0;
        double media;

        System.out.print("digite o valor de n :");
        n= entrada.nextInt();

        for(int i=1;i<=n;i++)
        {
            soma+=i;
            somaquadrados+=i*i;

        }
        media=(double) soma/n;
        System.out.print("soma " + soma +"\n");
        System.out.print("soma dos quadrados " + somaquadrados+"\n");
        System.out.print("media " + media+"\n");

    }
}
