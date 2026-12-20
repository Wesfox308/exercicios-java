package atividades;
import java.util.Scanner;
public class exe18
{
    public static void main(String[] args)
    {
        Scanner entrada= new Scanner(System.in);
        int opcao;

        System.out.print("Entre as opçoes abaixo  : \n [1] \n [2] \n [3]\nescolha somente uma :");
        opcao= entrada.nextInt();

        while (opcao!=1 && opcao!=2 && opcao!=3)
        {
            System.out.print("escolha invalida\n");
            System.out.print("porfavor escolher somente entre as opções : \n [1] \n [2] \n [3]\nResposta :");
            opcao= entrada.nextInt();
        }

        switch (opcao)
        {
            case 1:
                System.out.print("31 de maio de 2006");
                break;
            case 2:
                System.out.print("20 de outubro de 1988");
                break;
            case 3:
                System.out.print("01 de maio de 2003");
                break;

        }
    }
}
