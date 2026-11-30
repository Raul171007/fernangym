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

        //Variables clase 1
        String nombreClase1 = "";
        String categoriaClase1 = "";
        String descripcionClase1 = "";
        String fechaClase1 = "";
        String horaClase1 = "";
        int salaClase1 = 0;
        int aforoClase1 = 0;
        String descripcionPlazaComunC1 = "";
        int inscritosClase1 = 0;
        int plazasComunesC1 = 0;
        String descripcionPlazaVipC1 = "";
        int plazasVipC1 = 0;
        float precioPlazasComunesC1 = 0;
        float precioPlazasVipC1 = 0;

        //Variables clase 2
        String nombreClase2 = "";
        String categoriaClase2 = "";
        String descripcionClase2 = "";
        String fechaClase2 = "";
        String horaClase2 = "";
        int salaClase2 = 0;
        int aforoClase2 = 0;
        String descripcionPlazaComunC2 = "";
        int inscritosClase2 = 0;
        int plazasComunesC2 = 0;
        String descripcionPlazaVipC2 = "";
        int plazasVipC2 = 0;
        float precioPlazasComunesC2 = 0;
        float precioPlazasVipC2 = 0;

        //Variables clase 3
        String nombreClase3 = "";
        String categoriaClase3 = "";
        String descripcionClase3 = "";
        String fechaClase3 = "";
        String horaClase3 = "";
        int salaClase3 = 0;
        int aforoClase3 = 0;
        String descripcionPlazaComunC3 = "";
        int inscritosClase3 = 0;
        int plazasComunesC3 = 0;
        String descripcionPlazaVipC3 = "";
        int plazasVipC3 = 0;
        float precioPlazasComunesC3 = 0;
        float precioPlazasVipC3 = 0;

        //Variables socio1
        float saldoSocio1 = 100f;
        String amigosSocio1 = "";
        String nombreClase1Socio1 = "";
        String nombreClase2Socio1 = "";
        String nombreClase3Socio1 = "";

        //Variables socio2
        float saldoSocio2 = 100f;
        String amigosSocio2 = "";
        String nombreClase1Socio2 = "";
        String nombreClase2Socio2 = "";
        String nombreClase3Socio2 = "";

        //Variables Entranador
        float saldoEntrenador = 0f;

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
                                int cancelarClaseSocio1 = s.nextInt();

                                switch (cancelarClaseSocio1){
                                    case 1 -> nombreClase1Socio1 = "";
                                    case 2 -> nombreClase2Socio1 = "";
                                    case 3 -> nombreClase3Socio1 = "";
                                    default -> System.out.println("La clase no existe.");
                                }

                            }
                            case 2 -> {
                                int menuClasesSocio1 = 0;
                                do {
                                    System.out.println("---Clases---");
                                    System.out.println("¿A cuál te quieres inscribir?");
                                    System.out.println("\n1. " + nombreClase1 + " (" + categoriaClase1 + ")\nFecha: " + fechaClase1 + "\nHora: " + horaClase1 + "\nSala: " + salaClase1 +  "\nAforo: " + aforoClase1 + "\nPlazas comunes: " + plazasComunesC1 + "\nPlazas VIP: " + plazasVipC1 + "\nPrecio Común: " + precioPlazasComunesC1 + "\nPrecio VIP: " + precioPlazasVipC1);
                                    System.out.println("\n2. " + nombreClase2 + " (" + categoriaClase2 + ")\nFecha: " + fechaClase2 + "\nHora: " + horaClase2 + "\nSala: " + salaClase2 +  "\nAforo: " + aforoClase2 + "\nPlazas comunes: " + plazasComunesC2 + "\nPlazas VIP: " + plazasVipC2 + "\nPrecio Común: " + precioPlazasComunesC2 + "\nPrecio VIP: " + precioPlazasVipC2);
                                    System.out.println("\n3. " + nombreClase3 + " (" + categoriaClase3 + ")\nFecha: " + fechaClase3 + "\nHora: " + horaClase3 + "\nSala: " + salaClase3 +  "\nAforo: " + aforoClase3 + "\nPlazas comunes: " + plazasComunesC3 + "\nPlazas VIP: " + plazasVipC3 + "\nPrecio Común: " + precioPlazasComunesC3 + "\nPrecio VIP: " + precioPlazasVipC3);
                                    System.out.println("4. Salir");
                                    menuClasesSocio1 = s.nextInt();

                                    switch (menuClasesSocio1) {
                                        case 1 -> {
                                            if (nombreClase1Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC1) {
                                                nombreClase1Socio1 = nombreClase1;
                                                saldoSocio1-=precioPlazasComunesC1;
                                                saldoEntrenador+=precioPlazasComunesC1 * 0.9f;
                                                inscritosClase1++;
                                            } else if (nombreClase2Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC1){
                                                nombreClase2Socio1 = nombreClase1;
                                                saldoSocio1-=precioPlazasComunesC1;
                                                saldoEntrenador+=precioPlazasComunesC1 * 0.9f;
                                                inscritosClase1++;
                                            } else if (nombreClase3Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC1){
                                                nombreClase3Socio1 = nombreClase1;
                                                saldoSocio1-=precioPlazasComunesC1;
                                                saldoEntrenador+=precioPlazasComunesC1 * 0.9f;
                                                inscritosClase1++;
                                            } else {
                                                System.out.println("Todas sus clases están completas o no tiene saldo.");
                                            }
                                        }
                                        case 2 -> {
                                            if (nombreClase1Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC2) {
                                                nombreClase1Socio1 = nombreClase2;
                                                saldoSocio1-=precioPlazasComunesC2;
                                                saldoEntrenador+=precioPlazasComunesC2 * 0.9f;
                                                inscritosClase2++;
                                            } else if (nombreClase2Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC2){
                                                nombreClase2Socio1 = nombreClase2;
                                                saldoSocio1-=precioPlazasComunesC2;
                                                saldoEntrenador+=precioPlazasComunesC2 * 0.9f;
                                                inscritosClase2++;
                                            } else if (nombreClase3Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC2){
                                                nombreClase3Socio1 = nombreClase2;
                                                saldoSocio1-=precioPlazasComunesC2;
                                                saldoEntrenador+=precioPlazasComunesC2 * 0.9f;
                                                inscritosClase2++;
                                            } else {
                                                System.out.println("Todas sus clases están completas o no tiene saldo.");
                                            }
                                        }
                                        case 3 -> {
                                            if (nombreClase1Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC3) {
                                                nombreClase1Socio1 = nombreClase3;
                                                saldoSocio1-=precioPlazasComunesC3;
                                                saldoEntrenador+=precioPlazasComunesC3 * 0.9f;
                                                inscritosClase3++;
                                            } else if (nombreClase2Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC3){
                                                nombreClase2Socio1 = nombreClase3;
                                                saldoSocio1-=precioPlazasComunesC3;
                                                saldoEntrenador+=precioPlazasComunesC3 * 0.9f;
                                                inscritosClase3++;
                                            } else if (nombreClase3Socio1.equals("") && saldoSocio1 >= precioPlazasComunesC3){
                                                nombreClase3Socio1 = nombreClase3;
                                                saldoSocio1-=precioPlazasComunesC3;
                                                saldoEntrenador+=precioPlazasComunesC3 * 0.9f;
                                                inscritosClase3++;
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
                                int cancelarClaseSocio2 = s.nextInt();

                                switch (cancelarClaseSocio2){
                                    case 1 -> nombreClase1Socio2 = "";
                                    case 2 -> nombreClase2Socio2 = "";
                                    case 3 -> nombreClase3Socio2 = "";
                                    default -> System.out.println("La clase no existe.");
                                }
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
                                                saldoSocio2-=precioPlazasComunesC1;
                                                saldoEntrenador+=precioPlazasComunesC1 * 0.9f;
                                                inscritosClase1++;
                                            } else if (nombreClase2Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC1){
                                                nombreClase2Socio2 = nombreClase1;
                                                saldoSocio2-=precioPlazasComunesC1;
                                                saldoEntrenador+=precioPlazasComunesC1 * 0.9f;
                                                inscritosClase1++;
                                            } else if (nombreClase3Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC1){
                                                nombreClase3Socio2 = nombreClase1;
                                                saldoSocio2-=precioPlazasComunesC1;
                                                saldoEntrenador+=precioPlazasComunesC1 * 0.9f;
                                                inscritosClase1++;
                                            } else {
                                                System.out.println("Todas sus clases están completas o no tiene saldo.");
                                            }
                                        }
                                        case 2 -> {
                                            if (nombreClase1Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC2) {
                                                nombreClase1Socio2 = nombreClase2;
                                                saldoSocio2-=precioPlazasComunesC2;
                                                saldoEntrenador+=precioPlazasComunesC2 * 0.9f;
                                                inscritosClase2++;
                                            } else if (nombreClase2Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC2){
                                                nombreClase2Socio2 = nombreClase2;
                                                saldoSocio2-=precioPlazasComunesC2;
                                                saldoEntrenador+=precioPlazasComunesC2 * 0.9f;
                                                inscritosClase2++;
                                            } else if (nombreClase3Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC2){
                                                nombreClase3Socio2 = nombreClase2;
                                                saldoSocio2-=precioPlazasComunesC2;
                                                saldoEntrenador+=precioPlazasComunesC2 * 0.9f;
                                                inscritosClase2++;
                                            } else {
                                                System.out.println("Todas sus clases están completas o no tiene saldo.");
                                            }
                                        }
                                        case 3 -> {
                                            if (nombreClase1Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC3) {
                                                nombreClase1Socio2 = nombreClase3;
                                                saldoSocio2-=precioPlazasComunesC3;
                                                saldoEntrenador+=precioPlazasComunesC3 * 0.9f;
                                                inscritosClase3++;
                                            } else if (nombreClase2Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC3){
                                                nombreClase2Socio2 = nombreClase3;
                                                saldoSocio2-=precioPlazasComunesC3;
                                                saldoEntrenador+=precioPlazasComunesC3 * 0.9f;
                                                inscritosClase3++;
                                            } else if (nombreClase3Socio2.equals("") && saldoSocio2 >= precioPlazasComunesC3){
                                                nombreClase3Socio2 = nombreClase3;
                                                saldoSocio2-=precioPlazasComunesC3;
                                                saldoEntrenador+=precioPlazasComunesC3 * 0.9f;
                                                inscritosClase3++;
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

                case 100 -> {
                    int menuEntrenador = 0;
                    do {
                        System.out.println("Saldo: " + saldoEntrenador);
                        System.out.println("---Menú---");
                        System.out.println("1. Mis clases");
                        System.out.println("2. Cartera digital");
                        System.out.println("3. Configuración");
                        System.out.println("4. Cerrar sesión");
                        menuEntrenador = s.nextInt();

                        switch (menuEntrenador) {
                            case 1 -> {
                                int menuClasesEntrenador = 0;
                                do{
                                    System.out.println("---Mis clases---");
                                    System.out.println("Selecciona una clase para modificarla o eliminarla, si el hueco está vacío podras añadir una clase en ese lugar: ");
                                    System.out.println("\n1. " + nombreClase1 + " (" + categoriaClase1 + ")\nFecha: " + fechaClase1 + "\nHora: " + horaClase1 + "\nSala: " + salaClase1 +  "\nAforo: " + aforoClase1 + "\nPlazas comunes: " + plazasComunesC1 + "\nPlazas VIP: " + plazasVipC1 + "\nPrecio Común: " + precioPlazasComunesC1 + "\nPrecio VIP: " + precioPlazasVipC1);
                                    System.out.println("\n2. " + nombreClase2 + " (" + categoriaClase2 + ")\nFecha: " + fechaClase2 + "\nHora: " + horaClase2 + "\nSala: " + salaClase2 +  "\nAforo: " + aforoClase2 + "\nPlazas comunes: " + plazasComunesC2 + "\nPlazas VIP: " + plazasVipC2 + "\nPrecio Común: " + precioPlazasComunesC2 + "\nPrecio VIP: " + precioPlazasVipC2);
                                    System.out.println("\n3. " + nombreClase3 + " (" + categoriaClase3 + ")\nFecha: " + fechaClase3 + "\nHora: " + horaClase3 + "\nSala: " + salaClase3 +  "\nAforo: " + aforoClase3 + "\nPlazas comunes: " + plazasComunesC3 + "\nPlazas VIP: " + plazasVipC3 + "\nPrecio Común: " + precioPlazasComunesC3 + "\nPrecio VIP: " + precioPlazasVipC3);
                                    System.out.println("\n4.Salir");
                                    menuClasesEntrenador = s.nextInt();

                                    switch (menuClasesEntrenador){
                                        case 1 -> {
                                            int menuClase1Entrenador=0;
                                            do{
                                                System.out.println("1. Eliminar");
                                                System.out.println("2. Añadir o modificar");
                                                System.out.println("3. Salir");
                                                menuClase1Entrenador = s.nextInt();
                                                String salto = s.nextLine();

                                                switch (menuClase1Entrenador) {
                                                    case 1 ->{
                                                        nombreClase1 = "";
                                                        categoriaClase1 = "";
                                                        descripcionClase1 = "";
                                                        fechaClase1 = "";
                                                        horaClase1 = "";
                                                        salaClase1 = 0;
                                                        aforoClase1 = 0;
                                                        descripcionPlazaComunC1 = "";
                                                        inscritosClase1 = 0;
                                                        plazasComunesC1 = 0;
                                                        descripcionPlazaVipC1 = "";
                                                        plazasVipC1 = 0;
                                                        precioPlazasComunesC1 = 0;
                                                        precioPlazasVipC1 = 0;
                                                    }
                                                    case 2 ->{
                                                        System.out.println("Nombre: ");
                                                        nombreClase1 = s.nextLine();
                                                        System.out.println("Categoria: ");
                                                        categoriaClase1 = s.nextLine();
                                                        System.out.println("Fecha: ");
                                                        fechaClase1 = s.nextLine();
                                                        System.out.println("Hora: ");
                                                        horaClase1 = s.nextLine();
                                                        System.out.println("Sala: ");
                                                        salaClase1 = s.nextInt();
                                                        System.out.println("Aforo: ");
                                                        aforoClase1 = s.nextInt();
                                                        System.out.println("Plazas comunes: ");
                                                        plazasComunesC1 = s.nextInt();
                                                        System.out.println("Plazas VIP: ");
                                                        plazasVipC1 = s.nextInt();
                                                        System.out.println("Precio plaza comun: ");
                                                        precioPlazasComunesC1 = s.nextFloat();
                                                        System.out.println("Precio plaza VIP: ");
                                                        precioPlazasVipC1 = s.nextFloat();
                                                    }
                                                    case 3 -> System.out.println("");
                                                    default -> System.out.println("Ese número no está en el menú");
                                                }
                                            } while (menuClase1Entrenador != 3);
                                        }
                                        case 2 -> {
                                            int menuClase2Entrenador=0;
                                            do{
                                                System.out.println("1. Eliminar");
                                                System.out.println("2. Añadir o modificar");
                                                System.out.println("3. Salir");
                                                menuClase2Entrenador = s.nextInt();
                                                String salto = s.nextLine();

                                                switch (menuClase2Entrenador) {
                                                    case 1 ->{
                                                        nombreClase2 = "";
                                                        categoriaClase2 = "";
                                                        descripcionClase2 = "";
                                                        fechaClase2 = "";
                                                        horaClase2 = "";
                                                        salaClase2 = 0;
                                                        aforoClase2 = 0;
                                                        descripcionPlazaComunC2 = "";
                                                        inscritosClase2 = 0;
                                                        plazasComunesC2 = 0;
                                                        descripcionPlazaVipC2 = "";
                                                        plazasVipC2 = 0;
                                                        precioPlazasComunesC2 = 0;
                                                        precioPlazasVipC2 = 0;
                                                    }
                                                    case 2 ->{
                                                        System.out.println("Nombre: ");
                                                        nombreClase2 = s.nextLine();
                                                        System.out.println("Categoria: ");
                                                        categoriaClase2 = s.next();
                                                        System.out.println("Fecha: ");
                                                        fechaClase2 = s.nextLine();
                                                        System.out.println("Hora: ");
                                                        horaClase2 = s.next();
                                                        System.out.println("Sala: ");
                                                        salaClase2 = s.nextInt();
                                                        System.out.println("Aforo: ");
                                                        aforoClase2 = s.nextInt();
                                                        System.out.println("Plazas comunes: ");
                                                        plazasComunesC2 = s.nextInt();
                                                        System.out.println("Plazas VIP: ");
                                                        plazasVipC2 = s.nextInt();
                                                        System.out.println("Precio plaza comun: ");
                                                        precioPlazasComunesC2 = s.nextFloat();
                                                        System.out.println("Precio plaza VIP: ");
                                                        precioPlazasVipC2 = s.nextFloat();
                                                    }
                                                    case 3 -> System.out.println(" ");
                                                    default -> System.out.println("Ese número no está en el menú");
                                                }
                                            } while (menuClase2Entrenador != 3);
                                        }
                                        case 3 -> {
                                            int menuClase3Entrenador=0;
                                            do{
                                                System.out.println("1. Eliminar");
                                                System.out.println("2. Añadir o modificar");
                                                System.out.println("3. Salir");
                                                menuClase3Entrenador = s.nextInt();
                                                String salto = s.nextLine();

                                                switch (menuClase3Entrenador) {
                                                    case 1 ->{
                                                        nombreClase3 = "";
                                                        categoriaClase3 = "";
                                                        descripcionClase3 = "";
                                                        fechaClase3 = "";
                                                        horaClase3 = "";
                                                        salaClase3 = 0;
                                                        aforoClase3 = 0;
                                                        descripcionPlazaComunC3 = "";
                                                        inscritosClase3 = 0;
                                                        plazasComunesC3 = 0;
                                                        descripcionPlazaVipC3 = "";
                                                        plazasVipC3 = 0;
                                                        precioPlazasComunesC3 = 0;
                                                        precioPlazasVipC3 = 0;
                                                    }
                                                    case 2 ->{
                                                        System.out.println("Nombre: ");
                                                        nombreClase3 = s.nextLine();
                                                        System.out.println("Categoria: ");
                                                        categoriaClase3 = s.nextLine();
                                                        System.out.println("Fecha: ");
                                                        fechaClase3 = s.nextLine();
                                                        System.out.println("Hora: ");
                                                        horaClase3 = s.nextLine();
                                                        System.out.println("Sala: ");
                                                        salaClase3 = s.nextInt();
                                                        System.out.println("Aforo: ");
                                                        aforoClase3 = s.nextInt();
                                                        System.out.println("Plazas comunes: ");
                                                        plazasComunesC3 = s.nextInt();
                                                        System.out.println("Plazas VIP: ");
                                                        plazasVipC3 = s.nextInt();
                                                        System.out.println("Precio plaza comun: ");
                                                        precioPlazasComunesC3 = s.nextFloat();
                                                        System.out.println("Precio plaza VIP: ");
                                                        precioPlazasVipC3 = s.nextFloat();
                                                    }
                                                    case 3 -> System.out.println("");
                                                    default -> System.out.println("Ese número no está en el menú");
                                                }
                                            } while (menuClase3Entrenador != 3);
                                        }
                                    }
                                } while (menuClasesEntrenador != 4);

                            }
                            case 2 -> {
                                int menuCarteraEntrenador = 0;
                                do {
                                    System.out.println("Saldo: " + saldoEntrenador);
                                    System.out.println("1. Añadir saldo");
                                    System.out.println("2. Retirar saldo");
                                    System.out.println("3. Salir");
                                    menuCarteraEntrenador = s.nextInt();

                                    switch (menuCarteraEntrenador) {
                                        case 1 -> {
                                            System.out.println("¿Cuánto quiere añadir?");
                                            int aniadir = s.nextInt();
                                            saldoEntrenador += aniadir;
                                        }
                                        case 2 -> {
                                            System.out.println("¿Cuánto quiere retirar?");
                                            int retirar = s.nextInt();
                                            saldoEntrenador -= retirar;
                                        }
                                        case 3 -> {

                                        }
                                        default -> System.out.println("Número no válido");
                                    }
                                } while (menuCarteraEntrenador != 3);
                            }
                            case 3 -> {
                                System.out.println("---Configuración---");
                                System.out.println("Introduce el nuevo nombre de usuario: ");
                                userEntrenador = s.next();
                                System.out.println("Introduce la nueva contraseña: ");
                                passEntrenador = s.next();
                            }
                            case 4 -> {
                                System.out.println("Hasta pronto");
                            }
                            default -> System.out.println("Ese número no está en el menú.");
                        }

                    } while (menuEntrenador != 4);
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

