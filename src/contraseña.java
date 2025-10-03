import java.util.Scanner;

public class contraseña {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String usuario = new String("JOSUE");
        String contraseña = new String("123456");

        String user;
        String password;

        while (true) {

            System.out.printf("Ingrese un usuario: ");

            user = sc.nextLine();

            System.out.print("Ingrese una contraseña: ");

            password = sc.nextLine();

            if (password.equals(contraseña) || user.equals(usuario)) {
                System.out.printf("ingresado con exito");
                break;
            }else {
                System.out.printf("no es correcto el usuario o la contraseña\nIngrese datos otra vez\n");
            }
        }
    }
}
