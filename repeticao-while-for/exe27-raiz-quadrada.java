package atividades;
import java.util.Scanner;
public class exe27
{
    public static void main(String[] args)
    {
        Scanner entrada=new Scanner(System.in);

        for(int i=1;i<=100;i++)
        {
            double raiz=Math.sqrt(i);
            System.out.printf("a raiz quadrado do numero %d é exatamente %.2f \n",i,raiz);

        }
    }
}
