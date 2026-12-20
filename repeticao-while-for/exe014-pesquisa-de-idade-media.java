package atividades;
import java.util.ArrayList;
import java.util.Scanner;
public class exe14
{
    public static void main(String[] args)
    {
        Scanner esntrada=new Scanner(System.in);
        ArrayList<Double> lista=new ArrayList<>();
        int idade=0;
        double soma=0,media;


        while(idade !=-1)
        {
            System.out.print("Se quise parar digite -1, se nao , escrava uma idade :");
            idade= esntrada.nextInt();
            if (idade !=-1)
                lista.add((double) idade);

        }
        System.out.println(lista);
        for (double idades : lista)
        {
            soma+=idades;
        }
        media=soma/ lista.size();
        System.out.print("idade das pessoas media das pessoas que participaram da pesquisa é "+media);
    }
}



