import java.util.Scanner;

public class SWITCH {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true){
            int op;
            System.out.println("Ingrese lo que quiere hacer:");
            System.out.println("1. Login simple");
            System.out.println("2. Login repetitivo");
            System.out.println("3. Tabla de multiplicar (for)");
            System.out.print("¿Qué opción eliges?: ");
            op = sc.nextInt();
            sc.nextLine();
            switch (op) {
                case 1: {
                    String usuario = "JOSUE";
                    String contraseña = "123456";

                    System.out.print("Ingrese un usuario: ");
                    String user = sc.nextLine();

                    System.out.print("Ingrese una contraseña: ");
                    String password = sc.nextLine();

                    if (user.equals(usuario) && password.equals(contraseña)) {
                        System.out.println("Ingresado con éxito.");
                    } else {
                        System.out.println("Usuario o contraseña incorrectos.");
                    }
                }
                case 2: {
                    String usuario = "JOSUE";
                    String contraseña = "123456";

                    while (true) {
                        System.out.print("Ingrese un usuario: ");
                        String user = sc.nextLine();

                        System.out.print("Ingrese una contraseña: ");
                        String password = sc.nextLine();

                        if (user.equals(usuario) && password.equals(contraseña)) {
                            System.out.println("Ingresado con éxito.");
                            break;
                        } else {
                            System.out.println("Usuario o contraseña incorrectos. Intente nuevamente.");
                        }
                    }

                }
                case 3: {
                    System.out.print("Ingrese un número para multiplicar: ");
                    int num1 = sc.nextInt();

                    for (int i = 1; i <= 14; i++) {
                        int m = num1 * i;
                        System.out.println(num1 + " * " + i + " = " + m);
                    }

                }
                default:
                    System.out.println("Opción inválida.\n");

            }
        }
    }
}
