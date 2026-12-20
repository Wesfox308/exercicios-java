package atividades;
public class exe28
{
    public static void main(String[] args)
    {
        String binario;

        for(int i=0;i<=100;i++)
        {

          binario=Integer.toBinaryString(i);
          System.out.printf("o numero %d é igual ao numero %s em binario\n",i,binario);
        }
    }
}
