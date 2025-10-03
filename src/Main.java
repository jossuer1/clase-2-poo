//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String usuario = new String("JOSUE");
        String contraseña = new String("123456");

        String user;
        String password;

        System.out.printf("Ingrese un usuario: ");
        user = sc.nextLine();
        System.out.println("Ingrese una contraseña");
        password = sc.nextLine();

        if (password.equals(contraseña) || user.equals(usuario)) {
            System.out.printf("ingresado con exito");
        }else {
            System.out.printf("no es correcto el usuario o la contraseña");
        }


    }
}