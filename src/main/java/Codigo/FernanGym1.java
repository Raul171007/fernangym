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

    // funciones

    public static int iniciarSesion(String userEntrada, String passEntrada) {
        if (userEntrada.equals(userAdmin) && passEntrada.equals(passAdmin)) {
            System.out.println("\nBienvenido Admin.");
            return 1000;
        } else if (userEntrada.equals(userEntrenador) && passEntrada.equals(passEntrenador)) {
            System.out.println("\nBienvenido Entrenador.");
            return 100;
        } else if (userEntrada.equals(userSocio1) && passEntrada.equals(passSocio1)) {
            System.out.println("\nBienvenido Socio.");
            return 1;
        } else if (userEntrada.equals(userSocio2) && passEntrada.equals(passSocio2)) {
            System.out.println("\nBienvenido Socio.");
            return 2;
        }
        return -1;
    }

    public static void mostrarMenuSocio(float saldo) {
        System.out.println("Saldo: " + saldo);
        System.out.println("---Menú---");
        System.out.println("1. Mis clases");
        System.out.println("2. Clases");
        System.out.println("3. Cartera digital");
        System.out.println("4. Invita a un amigo");
        System.out.println("5. Configuración");
        System.out.println("6. Cerrar sesión");
    }

    public static void mostrarMisClases(String c1, String c2, String c3) {
        System.out.println("---Mis clases---");
        System.out.println("Seleccione una clase para cancelar la inscripcion");
        System.out.println("1. " + c1);
        System.out.println("2. " + c2);
        System.out.println("3. " + c3);
    }

    public static void mostrarCatalogoClases(
            String n1, String cat1, String f1, int af1, int ins1, int p1,
            String n2, String cat2, String f2, int af2, int ins2, int p2,
            String n3, String cat3, String f3, int af3, int ins3, int p3) {
        System.out.println("---Clases---");
        System.out.println("¿A cuál te quieres inscribir?");
        System.out.println("\n1. " + n1 + " (" + cat1 + ")\nFecha: " + f1 + "\nAforo: " + af1 + "\nInscritos: " + ins1 + "\nPrecio Común: " + p1);
        System.out.println("\n2. " + n2 + " (" + cat2 + ")\nFecha: " + f2 + "\nAforo: " + af2 + "\nInscritos: " + ins2 + "\nPrecio Común: " + p2);
        System.out.println("\n3. " + n3 + " (" + cat3 + ")\nFecha: " + f3 + "\nAforo: " + af3 + "\nInscritos: " + ins3 + "\nPrecio Común: " + p3);
        System.out.println("4. Salir");
    }

    public static boolean puedeInscribirse(String c1, String c2, String c3, float saldo, int precio) {
        boolean tieneHueco = c1.equals("") || c2.equals("") || c3.equals("");
        return tieneHueco && saldo >= precio;
    }

    public static float gestionarCartera(float saldoActual, Scanner s) {
        int menuCartera = 0;
        do {
            System.out.println("Saldo: " + saldoActual);
            System.out.println("1. Añadir saldo");
            System.out.println("2. Retirar saldo");
            System.out.println("3. Salir");
            menuCartera = s.nextInt();

            switch (menuCartera) {
                case 1 -> {
                    System.out.println("¿Cuánto quiere añadir?");
                    int aniadir = s.nextInt();
                    saldoActual += aniadir;
                }
                case 2 -> {
                    System.out.println("¿Cuánto quiere retirar?");
                    int retirar = s.nextInt();
                    saldoActual -= retirar;
                }
                case 3 -> {

                }
                default -> System.out.println("Número no válido");
            }
        } while (menuCartera != 3);

        return saldoActual;
    }

    public static String gestionarAmigos(String amigosActuales, Scanner s) {
        int menuAmigo = 0;
        do {
            System.out.println("---Amigos---");
            System.out.println("1. Ver amigos");
            System.out.println("2. Añadir amigo");
            System.out.println("3. Salir");
            menuAmigo = s.nextInt();

            switch (menuAmigo) {
                case 1 -> {
                    System.out.println(amigosActuales);
                }
                case 2 -> {
                    System.out.println("Escribe el correo de tu amigo: ");
                    String correoAmigo = s.next();
                    amigosActuales += correoAmigo + "\n";
                }
                case 3 -> {

                }
                default -> System.out.println("Número no válido");
            }
        } while (menuAmigo != 3);

        return amigosActuales;
    }

    public static void main(String[] args) {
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

            validacion = iniciarSesion(userEntrada, passEntrada);

            if (validacion == -1) {
                System.out.println("\nUsuario y/o contraseña incorrectos, inténtelo de nuevo.\n");
                intentos--;
            }

            switch (validacion) {
                case 1 -> {
                    int menuSocio = 0;
                    do {
                        mostrarMenuSocio(saldoSocio1);
                        menuSocio = s.nextInt();

                        switch (menuSocio) {
                            case 1 -> {
                                mostrarMisClases(nombreClase1Socio1, nombreClase2Socio1, nombreClase3Socio1);
                            }
                            case 2 -> {
                                int menuClasesSocio1 = 0;
                                do {
                                    mostrarCatalogoClases(
                                            nombreClase1, categoriaClase1, fechaClase1, aforoClase1, inscritosClase1, precioPlazasComunesC1,
                                            nombreClase2, categoriaClase2, fechaClase2, aforoClase2, inscritosClase2, precioPlazasComunesC2,
                                            nombreClase3, categoriaClase3, fechaClase3, aforoClase3, inscritosClase3, precioPlazasComunesC3
                                    );
                                    menuClasesSocio1 = s.nextInt();

                                    switch (menuClasesSocio1) {
                                        case 1 -> {
                                            if (puedeInscribirse(nombreClase1Socio1, nombreClase2Socio1, nombreClase3Socio1, saldoSocio1, precioPlazasComunesC1)) {
                                                if (nombreClase1Socio1.equals("")) {
                                                    nombreClase1Socio1 = nombreClase1;
                                                } else if (nombreClase2Socio1.equals("")) {
                                                    nombreClase2Socio1 = nombreClase1;
                                                } else if (nombreClase3Socio1.equals("")) {
                                                    nombreClase3Socio1 = nombreClase1;
                                                }
                                            } else {
                                                System.out.println("Todas sus clases están completas o no tiene saldo.");
                                            }
                                        }
                                        case 2 -> {
                                            if (puedeInscribirse(nombreClase1Socio1, nombreClase2Socio1, nombreClase3Socio1, saldoSocio1, precioPlazasComunesC2)) {
                                                if (nombreClase1Socio1.equals("")) {
                                                    nombreClase1Socio1 = nombreClase2;
                                                } else if (nombreClase2Socio1.equals("")) {
                                                    nombreClase2Socio1 = nombreClase2;
                                                } else if (nombreClase3Socio1.equals("")) {
                                                    nombreClase3Socio1 = nombreClase2;
                                                }
                                            } else {
                                                System.out.println("Todas sus clases están completas o no tiene saldo.");
                                            }
                                        }
                                        case 3 -> {
                                            if (puedeInscribirse(nombreClase1Socio1, nombreClase2Socio1, nombreClase3Socio1, saldoSocio1, precioPlazasComunesC3)) {
                                                if (nombreClase1Socio1.equals("")) {
                                                    nombreClase1Socio1 = nombreClase3;
                                                } else if (nombreClase2Socio1.equals("")) {
                                                    nombreClase2Socio1 = nombreClase3;
                                                } else if (nombreClase3Socio1.equals("")) {
                                                    nombreClase3Socio1 = nombreClase3;
                                                }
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
                                saldoSocio1 = gestionarCartera(saldoSocio1, s);
                            }
                            case 4 -> {
                                amigosSocio1 = gestionarAmigos(amigosSocio1, s);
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
                        mostrarMenuSocio(saldoSocio2);
                        menuSocio = s.nextInt();

                        switch (menuSocio) {
                            case 1 -> {
                                mostrarMisClases(nombreClase1Socio2, nombreClase2Socio2, nombreClase3Socio2);
                            }
                            case 2 -> {
                                int menuClasesSocio2 = 0;
                                do {
                                    mostrarCatalogoClases(
                                            nombreClase1, categoriaClase1, fechaClase1, aforoClase1, inscritosClase1, precioPlazasComunesC1,
                                            nombreClase2, categoriaClase2, fechaClase2, aforoClase2, inscritosClase2, precioPlazasComunesC2,
                                            nombreClase3, categoriaClase3, fechaClase3, aforoClase3, inscritosClase3, precioPlazasComunesC3
                                    );
                                    menuClasesSocio2 = s.nextInt();

                                    switch (menuClasesSocio2) {
                                        case 1 -> {
                                            if (puedeInscribirse(nombreClase1Socio2, nombreClase2Socio2, nombreClase3Socio2, saldoSocio2, precioPlazasComunesC1)) {
                                                if (nombreClase1Socio2.equals("")) {
                                                    nombreClase1Socio2 = nombreClase1;
                                                } else if (nombreClase2Socio2.equals("")) {
                                                    nombreClase2Socio2 = nombreClase1;
                                                } else if (nombreClase3Socio2.equals("")) {
                                                    nombreClase3Socio2 = nombreClase1;
                                                }
                                            } else {
                                                System.out.println("Todas sus clases están completas o no tiene saldo.");
                                            }
                                        }
                                        case 2 -> {
                                            if (puedeInscribirse(nombreClase1Socio2, nombreClase2Socio2, nombreClase3Socio2, saldoSocio2, precioPlazasComunesC2)) {
                                                if (nombreClase1Socio2.equals("")) {
                                                    nombreClase1Socio2 = nombreClase2;
                                                } else if (nombreClase2Socio2.equals("")) {
                                                    nombreClase2Socio2 = nombreClase2;
                                                } else if (nombreClase3Socio2.equals("")) {
                                                    nombreClase3Socio2 = nombreClase2;
                                                }
                                            } else {
                                                System.out.println("Todas sus clases están completas o no tiene saldo.");
                                            }
                                        }
                                        case 3 -> {
                                            if (puedeInscribirse(nombreClase1Socio2, nombreClase2Socio2, nombreClase3Socio2, saldoSocio2, precioPlazasComunesC3)) {
                                                if (nombreClase1Socio2.equals("")) {
                                                    nombreClase1Socio2 = nombreClase3;
                                                } else if (nombreClase2Socio2.equals("")) {
                                                    nombreClase2Socio2 = nombreClase3;
                                                } else if (nombreClase3Socio2.equals("")) {
                                                    nombreClase3Socio2 = nombreClase3;
                                                }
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
                                saldoSocio2 = gestionarCartera(saldoSocio2, s);
                            }
                            case 4 -> {
                                amigosSocio2 = gestionarAmigos(amigosSocio2, s);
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