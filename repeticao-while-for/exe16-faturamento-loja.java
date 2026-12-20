package atividades;
import java.util.Scanner;
public class exe16
{
    public static void main(String[] args)
    {
        Scanner entrada=new Scanner(System.in);
        String nome,resposta;
        double preco_unitario,vendido_mes,total_mercadoria,fechamento=0;

        System.out.print("vamos começar? ");
        resposta= entrada.nextLine();

        while (resposta.equalsIgnoreCase("sim"))
        {
            System.out.print("o nome da mercadoria: ");
            nome= entrada.nextLine();

            System.out.print("o preço unitario: ");
            preco_unitario=entrada.nextDouble();

            System.out.print("A quantidade vendida por mes: ");
            vendido_mes= entrada.nextDouble();
            entrada.nextLine();

            total_mercadoria=vendido_mes*preco_unitario;
            fechamento+=total_mercadoria;

            System.out.print("voce quer continuar? [sim/nao] ");
            resposta=entrada.nextLine();


        }
        System.out.print("o faturamento total da loja é de R$"+ fechamento);

    }
}

