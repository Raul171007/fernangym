package Codigo;

//git add . -> Añadir cambios
//git commit -m "" -> Nombrar el commit

import java.util.Scanner;

public class FernanGym1 {

    public static String userAdmin = "Admin";
    public static String passAdmin = "Admin";

    public static String userEntrenador = "Entrenador";
    public static String passEntrenador = "Entrenador";

    public static String userSocio1 = "Socio1";
    public static String passSocio1 = "Socio1";

    public static String userSocio2 = "Socio2";
    public static String passSocio2 = "Socio2";

    static void main() {
        Scanner s = new Scanner(System.in);

        int validacion = -1;
        int intentos = 3;

        String nombreClase1 = "";
        String nombreClase2 = "";
        String nombreClase3 = "";
        String categoriaClase1 = "";
        String categoriaClase2 = "";
        String categoriaClase3 = "";
        String descripcionClase1 = "";
        String descripcionClase2 = "";
        String descripcionClase3 = "";
        String fechaClase1 = "";
        String fechaClase2 = "";
        String fechaClase3 = "";
        String horaClase1 = "";
        String horaClase2 = "";
        String horaClase3 = "";
        int salaClase1 = 0;
        int salaClase2 = 0;
        int salaClase3 = 0;
        int aforoClase1 = 0;
        int aforoClase2 = 0;
        int aforoClase3 = 0;
        String descripcionPlazaComunC1 = "";
        String descripcionPlazaVipC1 = "";
        String descripcionPlazaComunC2 = "";
        String descripcionPlazaVipC2 = "";
        String descripcionPlazaComunC3 = "";
        String descripcionPlazaVipC3 = "";
        int inscritosClase1 = 0;
        int inscritosClase2 = 0;
        int inscritosClase3 = 0;
        int PlazasComunesC1 = 0;
        int PlazasVipC1 = 0;
        int PlazasComunesC2 = 0;
        int PlazasVipC2 = 0;
        int PlazasComunesC3 = 0;
        int PlazasVipC3 = 0;
        int precioPlazasComunesC1 = 0;
        int precioPlazasVipC1 = 0;
        int precioPlazasComunesC2 = 0;
        int precioPlazasVipC2 = 0;
        int precioPlazasComunesC3 = 0;
        int precioPlazasVipC3 = 0;
        float saldoSocio1 = 0f;
        float saldoSocio2 = 0f;
        String amigosSocio1 = "";
        String amigosSocio2 = "";

        String userEntrada = "";
        String passEntrada = "";

        do {
            System.out.println("Introduzca su usuario: ");
            userEntrada = s.nextLine();
            System.out.println("Introduzca su contraseña: ");
            passEntrada = s.nextLine();

            if (userEntrada.equals(userAdmin) && passEntrada.equals(passAdmin)) {
                System.out.println("\nBienvenido Admin.");
                validacion = 1000;
            } else if (userEntrada.equals(userEntrenador) && passEntrada.equals(passEntrenador)) {
                System.out.println("\nBienvenido Entrenador.");
                validacion = 100;
            } else if (userEntrada.equals(userSocio1) && passEntrada.equals(passSocio1)) {
                System.out.println("\nBienvenido Socio.");
                validacion = 1;
            } else if (userEntrada.equals(userSocio2) && passEntrada.equals(passSocio2)) {
                System.out.println("\nBienvenido Socio.");
                validacion = 2;
            } else {
                System.out.println("\nUsuario y/o contraseña incorrectos, inténtelo de nuevo.\n");
                intentos--;
            }

            switch (validacion) {
                case 1 -> {
                    int menuSocio = 0;
                    do {
                        System.out.println("---Menú---");
                        System.out.println("1. Mis clases");
                        System.out.println("2. Clases");
                        System.out.println("3. Cartera digital");
                        System.out.println("4. Invita a un amigo");
                        System.out.println("5. Configuración");
                        System.out.println("6. Cerrar sesión");
                        menuSocio = s.nextInt();

                        switch (menuSocio) {
                            case 1 -> {
                                System.out.println("---Mis clases---");
                                System.out.println("1. ");
                            }
                            case 2 -> {
                                System.out.println("---Clases---");
                                System.out.println("¿A cuál te quieres inscribir?");
                                System.out.println("1. " + nombreClase1 + " (" + categoriaClase1 + ")\nFecha: " + fechaClase1 + "\nAforo: " + aforoClase1 + "\nInscritos: " + inscritosClase1);
                                System.out.println("2. " + nombreClase2 + " (" + categoriaClase2 + ")\nFecha: " + fechaClase2 + "\nAforo: " + aforoClase2 + "\nInscritos: " + inscritosClase2);
                                System.out.println("3. " + nombreClase3 + " (" + categoriaClase3 + ")\nFecha: " + fechaClase3 + "\nAforo: " + aforoClase3 + "\nInscritos: " + inscritosClase3);
                                System.out.println("4. Salir");
                                int menuClasesSocio1 = s.nextInt();
                            }
                            case 3 -> {
                                int menuCarteraSocio1 = 0;
                                do {
                                    System.out.println("Saldo: " + saldoSocio1);
                                    System.out.println("1. Añadir saldo");
                                    System.out.println("2. Retirar saldo");
                                    System.out.println("3. Salir");
                                    menuCarteraSocio1 = s.nextInt();

                                    switch (menuCarteraSocio1) {
                                        case 1 -> {
                                            System.out.println("¿Cuánto quiere añadir?");
                                            int aniadir = s.nextInt();
                                            saldoSocio1 += aniadir;
                                        }
                                        case 2 -> {
                                            System.out.println("¿Cuánto quiere retirar?");
                                            int retirar = s.nextInt();
                                            saldoSocio1 -= retirar;
                                        }
                                        case 3 -> {

                                        }
                                        default -> System.out.println("Número no válido");
                                    }
                                } while (menuCarteraSocio1 != 3);

                            }
                            case 4 -> {
                                int menuAmigoSocio1 = 0;
                                do {
                                    System.out.println("---Amigos---");
                                    System.out.println("1. Ver amigos");
                                    System.out.println("2. Añadir amigo");
                                    System.out.println("3. Salir");
                                    menuAmigoSocio1 = s.nextInt();

                                    switch (menuAmigoSocio1) {
                                        case 1 -> {
                                            System.out.println(amigosSocio1);
                                        }
                                        case 2 -> {
                                            System.out.println("Escribe el correo de tu amigo: ");
                                            String correoAmigo = s.next();

                                            amigosSocio1 += correoAmigo + "\n";
                                        }
                                        case 3 -> {

                                        }
                                        default -> System.out.println("Número no válido");
                                    }
                                } while (menuAmigoSocio1 != 3);
                            }
                            case 5 -> {
                                System.out.println("---Configuración---");
                                System.out.println("Introduce el nuevo nombre de usuario: ");
                                userSocio1 = s.next();
                                System.out.println("Introduce la nueva contraseña: ");
                                passSocio1 = s.next();
                            }
                            case 6 -> {
                                System.out.println("Hasta pronto");
                            }
                            default -> System.out.println("Ese número no está en el menú.");
                        }

                    } while (menuSocio != 6);
                }
            }

        } while (validacion == -1 && intentos > 0);

        if (intentos == 0) {
            System.out.println("Te has quedado sin intentos.");
        }

    }
}

