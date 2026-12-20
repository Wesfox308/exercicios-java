package atividades;
import java.util.Scanner;
public class exe009
{
    public static void main(String[] args)
    {
        Scanner entrada=new Scanner(System.in);
        double n1,n2,n3,media;

        System.out.print("escreva a primeira nota");
        n1= entrada.nextDouble();
        System.out.print("escreva a segunda nota");
        n2= entrada.nextDouble();
        System.out.print("escreva a terceira nota");
        n3= entrada.nextDouble();
        media=(n1+n2+n3)/3;

        if (media>=8 && media<=10)
        {
            System.out.print("ganhou nota A,passou");
        }
        else if (media>=7)
        {
            System.out.print("ganhou nota B,passou");
        }
        else if (media>=6)
        {
            System.out.print("ganhou nota C,passou");
        }
        else if (media>=5)
        {
            System.out.print("ganhou nota D,reprovou");
        }
        else if (media>=0)
        {
            System.out.print("ganhou nota E,reprovou");
        }
    }

}
