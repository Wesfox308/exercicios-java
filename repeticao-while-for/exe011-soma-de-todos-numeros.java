package atividades;
import java.util.Scanner;
import java.util.ArrayList;
public class exe11
{
    public static void main(String[] args)
    {
        Scanner entrada=new Scanner(System.in);
        ArrayList<Integer> lista=new ArrayList<>();
        int num=10,numeros,soma;

        while (num!=0)
        {
            System.out.print("digite um numero: ");
            numeros= entrada.nextInt();
            lista.add(numeros);
            num-=1;
        }
        soma=0;
        for (int numero:lista)
        {
            soma+=numero;
        }
        System.out.print("a soma de todas os numeros"+lista);
        System.out.print("soma é "+soma);


    }
}
