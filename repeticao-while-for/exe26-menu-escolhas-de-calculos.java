package atividades;
import java.util.Scanner;
public class exe26
{
  public static void main(String[] args)
  {
      Scanner entrada=new Scanner(System.in);
      int escolha,n1,n2,soma,quadrado1,quadrado2;

      System.out.print("Escreva um numero");
      n1= entrada.nextInt();
      System.out.print("Escreva um outro numero");
      n2= entrada.nextInt();

      System.out.print("Menu de opções: \n"  +
              " [1] somar dois numeros.\n " +
              "[2] numero ao quadrado.\n " +
              "Digite a opção desejada: ");
      escolha= entrada.nextInt();
      while (escolha!=1 &&  escolha!=2)
      {
          System.out.print("Opção invalida\n" +
                  "Menu de opções: \n"  +
                  " [1] somar dois numeros.\n " +
                  "[2] numero ao quadrado.\n " +
                  "Digite a opção desejada: ");
          escolha= entrada.nextInt();
      }

      switch (escolha)
      {
          case 1:
              soma=n1+n2;
              System.out.print("o valor da soma dos numeros fornecidos sera de : "+soma);
              break;
          case 2:
              quadrado1=n1*n1;
              quadrado2=n2*n2;
              System.out.print("o valor do quadrado do numero "+n1+" é "+quadrado1+", e o do numero " +
                      n2+" é "+quadrado2);
              break;
      }
  }
}
