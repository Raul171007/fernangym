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

        String nombreClase1 = "Spinning";
        String nombreClase2 = "Yoga";
        String nombreClase3 = "Zumba";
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
        String amigosSocio1 = "";
        String nombreClase1Socio1 = "";
        String nombreClase2Socio1 = "";
        String nombreClase3Socio1 = "";

        float saldoSocio2 = 0f;
        String amigosSocio2 = "";
        String nombreClase1Socio2 = "";
        String nombreClase2Socio2 = "";
        String nombreClase3Socio2 = "";


        String userEntrada = "";
        String passEntrada = "";

        do {
            System.out.println("Introduzca su usuario: ");
            userEntrada = s.next();
            System.out.println("Introduzca su contraseña: ");
            passEntrada = s.next();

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
                        System.out.println("Saldo: " + saldoSocio1);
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
                                System.out.println("Seleccione una clase para cancelar la inscripcion");
                                System.out.println("1. " + nombreClase1Socio1);
                                System.out.println("2. " + nombreClase2Socio1);
                                System.out.println("3. " + nombreClase3Socio1);
                            }
                            case 2 -> {
                                int menuClasesSocio1 = 0;
                                do {
                                    System.out.println("---Clases---");
                                    System.out.println("¿A cuál te quieres inscribir?");
                                    System.out.println("\n1. " + nombreClase1 + " (" + categoriaClase1 + ")\nFecha: " + fechaClase1 + "\nAforo: " + aforoClase1 + "\nInscritos: " + inscritosClase1 + "\nPrecio Común: " + precioPlazasComunesC1/* + "\nPrecio VIP: " + precioPlazasVipC1*/);
                                    System.out.println("\n2. " + nombreClase2 + " (" + categoriaClase2 + ")\nFecha: " + fechaClase2 + "\nAforo: " + aforoClase2 + "\nInscritos: " + inscritosClase2 + "\nPrecio Común: " + precioPlazasComunesC2/* + "\nPrecio VIP: " + precioPlazasVipC2*/);
                                    System.out.println("\n3. " + nombreClase3 + " (" + categoriaClase3 + ")\nFecha: " + fechaClase3 + "\nAforo: " + aforoClase3 + "\nInscritos: " + inscritosClase3 + "\nPrecio Común: " + precioPlazasComunesC3/* + "\nPrecio VIP: " + precioPlazasVipC3*/);
                                    System.out.println("4. Salir");
                                    menuClasesSocio1 = s.nextInt();

                                    switch (menuClasesSocio1) {
                                        case 1 -> {
                                            if (nombreClase1Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC1) {
                                                nombreClase1Socio1 = nombreClase1;
                                            } else if (nombreClase2Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC1){
                                                nombreClase2Socio1 = nombreClase1;
                                            } else if (nombreClase3Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC1){
                                                nombreClase3Socio1 = nombreClase1;
                                            } else {
                                                System.out.println("Todas sus clases están completas o no tiene saldo.");
                                            }
                                        }
                                        case 2 -> {
                                            if (nombreClase1Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC2) {
                                                nombreClase1Socio1 = nombreClase2;
                                            } else if (nombreClase2Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC2){
                                                nombreClase2Socio1 = nombreClase2;
                                            } else if (nombreClase3Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC2){
                                                nombreClase3Socio1 = nombreClase2;
                                            } else {
                                                System.out.println("Todas sus clases están completas o no tiene saldo.");
                                            }
                                        }
                                        case 3 -> {
                                            if (nombreClase1Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC3) {
                                                nombreClase1Socio1 = nombreClase3;
                                            } else if (nombreClase2Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC3){
                                                nombreClase2Socio1 = nombreClase3;
                                            } else if (nombreClase3Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC3){
                                                nombreClase3Socio1 = nombreClase3;
                                            } else {
                                                System.out.println("Todas sus clases están completas o no tiene saldo.");
                                            }
                                        }
                                        case 4 -> {

                                        }
                                        default -> System.out.println("Ese número no está en el menú");
                                    }
                                } while (menuClasesSocio1 != 4);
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


                // Comentario menuSocio
                case 2 -> {
                    int menuSocio = 0;
                    do {
                        System.out.println("Saldo: " + saldoSocio2);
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
                                System.out.println("Seleccione una clase para cancelar la inscripcion");
                                System.out.println("1. " + nombreClase1Socio2);
                                System.out.println("2. " + nombreClase2Socio2);
                                System.out.println("3. " + nombreClase3Socio2);
                            }
                            case 2 -> {
                                int menuClasesSocio2 = 0;
                                do {
                                    System.out.println("---Clases---");
                                    System.out.println("¿A cuál te quieres inscribir?");
                                    System.out.println("\n1. " + nombreClase1 + " (" + categoriaClase1 + ")\nFecha: " + fechaClase1 + "\nAforo: " + aforoClase1 + "\nInscritos: " + inscritosClase1 + "\nPrecio: " + precioPlazasComunesC1/* + "\nPrecio VIP: " + precioPlazasVipC1*/);
                                    System.out.println("\n2. " + nombreClase2 + " (" + categoriaClase2 + ")\nFecha: " + fechaClase2 + "\nAforo: " + aforoClase2 + "\nInscritos: " + inscritosClase2 + "\nPrecio: " + precioPlazasComunesC2/* + "\nPrecio VIP: " + precioPlazasVipC2*/);
                                    System.out.println("\n3. " + nombreClase3 + " (" + categoriaClase3 + ")\nFecha: " + fechaClase3 + "\nAforo: " + aforoClase3 + "\nInscritos: " + inscritosClase3 + "\nPrecio: " + precioPlazasComunesC3/* + "\nPrecio VIP: " + precioPlazasVipC3*/);
                                    System.out.println("4. Salir");
                                    menuClasesSocio2 = s.nextInt();

                                    switch (menuClasesSocio2) {
                                        case 1 -> {
                                            if (nombreClase1Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC1) {
                                                nombreClase1Socio2 = nombreClase1;
                                            } else if (nombreClase2Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC1){
                                                nombreClase2Socio2 = nombreClase1;
                                            } else if (nombreClase3Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC1){
                                                nombreClase3Socio2 = nombreClase1;
                                            } else {
                                                System.out.println("Todas sus clases están completas o no tiene saldo.");
                                            }
                                        }
                                        case 2 -> {
                                            if (nombreClase1Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC2) {
                                                nombreClase1Socio2 = nombreClase2;
                                            } else if (nombreClase2Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC2){
                                                nombreClase2Socio2 = nombreClase2;
                                            } else if (nombreClase3Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC2){
                                                nombreClase3Socio2 = nombreClase2;
                                            } else {
                                                System.out.println("Todas sus clases están completas o no tiene saldo.");
                                            }
                                        }
                                        case 3 -> {
                                            if (nombreClase1Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC3) {
                                                nombreClase1Socio2 = nombreClase3;
                                            } else if (nombreClase2Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC3){
                                                nombreClase2Socio2 = nombreClase3;
                                            } else if (nombreClase3Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC3){
                                                nombreClase3Socio2 = nombreClase3;
                                            } else {
                                                System.out.println("Todas sus clases están completas o no tiene saldo.");
                                            }
                                        }
                                        case 4 -> {

                                        }
                                        default -> System.out.println("Ese número no está en el menú");
                                    }
                                } while (menuClasesSocio2 != 4);
                            }
                            case 3 -> {
                                int menuCarteraSocio2 = 0;
                                do {
                                    System.out.println("Saldo: " + saldoSocio2);
                                    System.out.println("1. Añadir saldo");
                                    System.out.println("2. Retirar saldo");
                                    System.out.println("3. Salir");
                                    menuCarteraSocio2 = s.nextInt();

                                    switch (menuCarteraSocio2) {
                                        case 1 -> {
                                            System.out.println("¿Cuánto quiere añadir?");
                                            int aniadir = s.nextInt();
                                            saldoSocio2 += aniadir;
                                        }
                                        case 2 -> {
                                            System.out.println("¿Cuánto quiere retirar?");
                                            int retirar = s.nextInt();
                                            saldoSocio2 -= retirar;
                                        }
                                        case 3 -> {

                                        }
                                        default -> System.out.println("Número no válido");
                                    }
                                } while (menuCarteraSocio2 != 3);

                            }
                            case 4 -> {
                                int menuAmigoSocio2 = 0;
                                do {
                                    System.out.println("---Amigos---");
                                    System.out.println("1. Ver amigos");
                                    System.out.println("2. Añadir amigo");
                                    System.out.println("3. Salir");
                                    menuAmigoSocio2 = s.nextInt();

                                    switch (menuAmigoSocio2) {
                                        case 1 -> {
                                            System.out.println(amigosSocio2);
                                        }
                                        case 2 -> {
                                            System.out.println("Escribe el correo de tu amigo: ");
                                            String correoAmigo = s.next();

                                            amigosSocio2 += correoAmigo + "\n";
                                        }
                                        case 3 -> {

                                        }
                                        default -> System.out.println("Número no válido");
                                    }
                                } while (menuAmigoSocio2 != 3);
                            }
                            case 5 -> {
                                System.out.println("---Configuración---");
                                System.out.println("Introduce el nuevo nombre de usuario: ");
                                userSocio2 = s.next();
                                System.out.println("Introduce la nueva contraseña: ");
                                passSocio2 = s.next();
                            }
                            case 6 -> {
                                System.out.println("Hasta pronto");
                            }
                            default -> System.out.println("Ese número no está en el menú.");
                        }

                    } while (menuSocio != 6);
                }
            }
            validacion = -1;
            intentos = 3;

        } while (validacion == -1 && intentos > 0);

        if (intentos == 0) {
            System.out.println("Te has quedado sin intentos.");
        }
    }
}

