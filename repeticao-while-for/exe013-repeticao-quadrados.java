package atividades;
import java.util.Scanner;
public class exe13
{
    public static void main(String[] args)
    {
        Scanner entrada=new Scanner(System.in);
        int i=0,quadrado;
        while(i!=-1)
        {
            System.out.print("caso queira parar digite -1 ,se nao ,digite um numero que mostrarei seu quadrado: ");
            i= entrada.nextInt();
            quadrado=i*i;
            if (quadrado!=1)
                System.out.print("o quadrado do numero "+i+" é: "+ quadrado +"\n");

        }
        System.out.print("acabou");
    }
}
