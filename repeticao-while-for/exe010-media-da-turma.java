package atividades;
import java.util.Scanner;
import java.util.ArrayList;
public class exe010
{
    public static void main(String[] args)
    {
        Scanner entrada=new Scanner(System.in);
        ArrayList<Double> lista=new ArrayList<>();
        int numero_de_alunos;
        double notas,soma=0,media;

        System.out.print("Quantos alunos tem na sala?");
        numero_de_alunos= entrada.nextInt();

        while(numero_de_alunos!=0)
        {
            System.out.print("qual a nota do aluno(a) :");
            notas= entrada.nextDouble();
            lista.add(notas);
            numero_de_alunos-=1;

        }
        System.out.println(lista);
        for (double nota : lista)
        {
            soma+=nota;
        }
        media=soma/ lista.size();
        System.out.print("media da turma"+media);
    }
}
