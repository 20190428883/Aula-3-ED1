import java.util.Scanner;

public class Algoritmo25 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int data, dia, mes, ano, mesAtualizado;
        System.out.print("\nDigite data no formato ddmmaa: ");
        data = scanner.nextInt();
        dia = data / 10000;
        mes = data % 10000;
        mesAtualizado = mes / 100;
        ano = data % 100;
        System.out.print("\nDIA:" + dia);
        System.out.print("\nMES:" + mesAtualizado);
        System.out.print("\nANO:" + ano);
        System.out.print("\n");
    }
}