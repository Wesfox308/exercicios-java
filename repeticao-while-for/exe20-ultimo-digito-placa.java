package atividades;
import java.util.Scanner;
public class exe20
{
    public static void main(String[] args)
    {
        Scanner entrada=new Scanner(System.in);
        int placa,digito_final;

        System.out.print("quais os ultimos 4 digitos da sua placa? \n" +
                "Resposta: " );
        placa= entrada.nextInt();
        digito_final=placa%10;

        switch (digito_final)
        {
            case 0:
                System.out.print("Placas que terminam com 0 devem " +
                        "realizar a vistoria em Janeiro " +
                        "do próximo ano");
                break;
            case 1:
                System.out.print("Placas que terminam com 1 devem " +
                        "realizar a vistoria em Fevereiro " +
                        "do próximo ano");
                break;
            case 2:
                System.out.print("Placas que terminam com 2 devem " +
                        "realizar a vistoria em Março " +
                        "do próximo ano");
                break;
            case 3:
                System.out.print("Placas que terminam com 3 devem " +
                        "realizar a vistoria em Abril " +
                        "do próximo ano");
                break;
            case 4:
                System.out.print("Placas que terminam com 4 devem " +
                        "realizar a vistoria em Maio " +
                        "do próximo ano");
                break;
            case 5:
                System.out.print("Placas que terminam com 5 devem " +
                        "realizar a vistoria em Junho " +
                        "do próximo ano");
                break;
            case 6:
                System.out.print("Placas que terminam com 6 devem " +
                        "realizar a vistoria em Setembro " +
                        "deste ano");
                break;
            case 7:
                System.out.print("Placas que terminam com 7 devem " +
                        "realizar a vistoria em Outubro " +
                        "deste ano");
                break;
            case 8:
                System.out.print("Placas que terminam com 8 devem " +
                        "realizar a vistoria em Novembro " +
                        "deste ano");
                break;
            case 9:
                System.out.print("Placas que terminam com 9 devem " +
                        "realizar a vistoria em Dezembro " +
                        "deste ano");
                break;
        }
    }
}
