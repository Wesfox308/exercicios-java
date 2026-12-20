package atividades;
import java.util.Scanner;

public class exe004 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int a, b, c, valor;

        System.out.print("escreva o valor do lado a");
        a = entrada.nextInt();
        System.out.print("escreva o valor do lado b");
        b = entrada.nextInt();
        System.out.print("escreva o valor do lado c");
        c = entrada.nextInt();

        if (a+b>c && b+c>a && a+c>b)
        {
            System.out.print("é possivel formar um triangulo");
        }
        else
        {
            System.out.print("nao é possivel");
        }
    }
}
