import java.util.Scanner;

public class Algoritmo40 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int quoc, rest, val1, val2;
        System.out.print("\nentre com o dividendo: ");
        val1 = scanner.nextInt();
        System.out.print("\nentre com divisor: ");
        val2 = scanner.nextInt();
        quoc = val1 / val2;
        rest = val1 % val2;
        System.out.println("\n\n");
        System.out.println("\ndividendo  : " + val1);
        System.out.println("\ndivisor  : " + val2);
        System.out.println("\nquociente  : " + quoc);
        System.out.println("\nresto  : " + rest);
        System.out.println("\n");
    }
}
