package atividades;
import java.util.Scanner;
public class exe29
{
    public static void main(String[] args)
    {
        Scanner entrada=new Scanner(System.in);
        String binario;
        int numero;

        System.out.print("escreva um numero binario: ");
        binario= entrada.nextLine();
        numero=Integer.parseInt(binario, 2);
        System.out.printf(" o numero %s em binario convertido" +
                " pra numero normal é %d ",binario,numero);
    }
}
