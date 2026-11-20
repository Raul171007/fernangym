package Codigo;

import java.util.Scanner;

//git add . -> Añadir cambios
//git commit -m "" -> Nombrar el commit

public class FernanGym1 {
    static void main() {
        Scanner s = new Scanner(System.in);

        String userAdmin = "Admin";
        String passAdmin = "Admin";

        String userEntrenador = "Entrenador";
        String passEntrenador = "Entrenador";

        String userSocio1 = "Socio1";
        String passSocio1 = "Socio1";

        String userSocio2 = "Socio2";
        String passSocio2 = "Socio2";

        String userEntrada = "";
        String passEntrada = "";

        int validacion = 0;

        do {
            System.out.println("Introduzca su usuario: ");
            userEntrada = s.nextLine();
            System.out.println("Introduzca su contraseña: ");
            passEntrada = s.nextLine();

            if (userEntrada.equals(userAdmin) && passEntrada.equals(passAdmin)) {
                System.out.println("\nBienvenido Admin.");
                validacion = 1;
            } else if (userEntrada.equals(userEntrenador) && passEntrada.equals(passEntrenador)){
                System.out.println("\nBienvenido Entrenador.");
                validacion = 1;
            } else if (userEntrada.equals(userSocio1) && passEntrada.equals(passSocio1)) {
                System.out.println("\nBienvenido Socio.");
                validacion = 1;
            } else if (userEntrada.equals(userSocio2) && passEntrada.equals(passSocio2)) {
                System.out.println("\nBienvenido Socio.");
                validacion = 1;
            } else {
                System.out.println("\nUsuario y/o contraseña incorrectos, inténtelo de nuevo.\n");
            }

        }while (validacion == 0);

    }
}
