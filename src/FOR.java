import java.util.Scanner;

public class FOR {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Ingrese el primer numero: ");
        int num1 = input.nextInt();
        for (int i = 1; i <= 14; i++) {
            int m = num1 * i;
            System.out.print(num1 +" * "+i+" = "+m+"\n");
        }
    }
}
