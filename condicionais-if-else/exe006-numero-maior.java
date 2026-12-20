package atividades;
import java.util.Scanner;
public class exe006
{
    public static void main(String[] args)
    {
        Scanner entrada=new Scanner(System.in);
        int n1,n2,n3;

        System.out.print("digite um valor");
        n1= entrada.nextInt();
        System.out.print("digite um valor");
        n2= entrada.nextInt();
        System.out.print("digite um valor");
        n3= entrada.nextInt();

        if (n1>n2 && n1>n3)
        {
            System.out.print(n1+"é maior");
        }
        else if (n2>n1 && n2>n3)
        {
            System.out.print(n2+"é maior");
        }
        else
        {
            System.out.print(n3+"é maior");
        }
    }


}
