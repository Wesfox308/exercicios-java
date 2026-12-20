package atividades;
import java.util.Scanner;
public class exe24
{
    public static void main(String[] args)
    {
        Scanner entrada =new Scanner(System.in);
        int key=1234,senha;

        System.out.print("Digite a senha: ");
        senha= entrada.nextInt();

        while (key!=senha)
        {
            System.out.print("Senha incorreta\n" +
                    "Digite novamente:");
            senha=entrada.nextInt();

        }
        System.out.print("Senha correta , pode passar");
    }
}
