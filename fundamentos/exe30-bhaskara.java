package atividades;
import java.util.Scanner;
public class exe30
{
    public static void main(String[] args)
    {
        Scanner entrada=new Scanner(System.in);
        int a,b,c;
        double delta,x1,x2,raizdelta;

        System.out.print("Escreva o valor de A: ");
        a= entrada.nextInt();
        System.out.print("Escreva o valor de B: ");
        b= entrada.nextInt();
        System.out.print("Escreva o valor de C: ");
        c= entrada.nextInt();

        delta=(b*b)-4*a*c;
        raizdelta=Math.sqrt(delta);
        x1=(-b-raizdelta)/(2*a);
        x2=(-b+raizdelta)/(2*a);

        System.out.printf("o x1 do resultado é %.2f \n",x1);
        System.out.printf("o x2  do resultado é %.2f \n",x2);
    }
}
