package atividades;
import java.util.Scanner;
public class exe008
{
 public static void main(String[] args)
 {
     Scanner entrada= new Scanner(System.in);
     double sal,aument;

     System.out.print("qual o salrio do funcionario");
     sal=entrada.nextDouble();

     if (sal<5000)
     {
         aument=((30.0/100)*sal)+sal;
         System.out.print("o salrio do funcionario é de :"+sal);
         System.out.print("com o aumento de 30% o salario vai para: "+aument);
     }
     else
     {
         System.out.print("seu salario atual ultrapassa 5k, nao tem aumento");
     }
 }
}
