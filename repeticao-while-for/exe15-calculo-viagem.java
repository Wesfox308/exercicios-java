package atividades;
import  java.util.Scanner;
public class exe15 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double litros, distancia;
        int viagens;
        double media, media_final, soma = 0;

        System.out.print("quantas viagens fez ");
        viagens = entrada.nextInt();

        for (int i = 0; i < viagens; i++) {

            System.out.print("quantos km andou? ");
            distancia = entrada.nextDouble();

            System.out.print("quantos litros gastou? ");
            litros = entrada.nextDouble();

            media = distancia / litros;
            soma += media;
        }
        media_final = soma / viagens;
        System.out.print(media_final);
    }
}
