package atividades;
import java.util.Scanner;

public class exe005
{
 public static void main(String[] args)
 {
     Scanner esntrada=new Scanner(System.in);
     int n1,n2,n3,n4;

     System.out.print("escreva o valor n1");
     n1= esntrada.nextInt();
     System.out.print("escreva o valor n2");
     n2= esntrada.nextInt();
     System.out.print("escreva o valor n3");
     n3= esntrada.nextInt();
     System.out.print("escreva o valor n4");
     n4= esntrada.nextInt();

     if (n1%2==0 && n1%3==0)
     {
         System.out.println(n1+"é divisivel por 2 e 3");
     }
     if (n2%2==0 && n2%3==0)
     {
         System.out.println(n2+"é divisivel por 2 e 3");
     }
     if (n3%2==0 && n3%3==0)
     {
         System.out.println(n3+"é divisivel por 2 e 3");
     }
     if (n4%2==0 && n4%3==0)
     {
         System.out.println(n4+"é divisivel por 2 e 3");
     }
 }
}
