package Codigo;

import utilidades.Funciones;
import java.util.Scanner;

/**
 * Clase principal de la aplicación de gestión de gimnasio FernanGym.
 * Implementa el sistema de acceso con doble factor (OTP), control de bloqueos
 * por intentos fallidos, gestión de clases, inscripciones en plazas comunes o VIP
 * y cartera digital para los perfiles Administrador, Entrenador y Socio.
 *
 * @author Raúl Gómez Vera
 * @author Rubén Jiménez
 * @version 2.0
 */
public class FernanGym1 {

    /** Nombre de usuario del administrador. */
    public static String userAdmin = "Admin";
    /** Contraseña del administrador. */
    public static String passAdmin = "Admin";

    /** Nombre de usuario del entrenador. */
    public static String userEntrenador = "Entrenador";
    /** Contraseña del entrenador. */
    public static String passEntrenador = "Entrenador";
    /** Indica si la cuenta del entrenador se encuentra bloqueada. */
    public static boolean bloqueadoEntrenador = false;
    /** Número de intentos de inicio de sesión restantes para el entrenador. */
    public static int intentosEntrenador = 3;

    /** Nombre de usuario del primer socio. */
    public static String userSocio1 = "Socio1";
    /** Contraseña del primer socio. */
    public static String passSocio1 = "Socio1";
    /** Indica si la cuenta del primer socio se encuentra bloqueada. */
    public static boolean bloqueadoSocio1 = false;
    /** Número de intentos de inicio de sesión restantes para el primer socio. */
    public static int intentosSocio1 = 3;

    /** Nombre de usuario del segundo socio. */
    public static String userSocio2 = "Socio2";
    /** Contraseña del segundo socio. */
    public static String passSocio2 = "Socio2";
    /** Indica si la cuenta del segundo socio se encuentra bloqueada. */
    public static boolean bloqueadoSocio2 = false;
    /** Número de intentos de inicio de sesión restantes para el segundo socio. */
    public static int intentosSocio2 = 3;

    /** Correo electrónico del administrador para el envío del código OTP. */
    public static String emailAdmin = "rubynjl22x@gmail.com";
    /** Correo electrónico del entrenador para el envío del código OTP. */
    public static String emailEntrenador = "rubenjimenezlendinez00@gmail.com";
    /** Correo electrónico del socio 1 para el envío del código OTP. */
    public static String emailSocio1 = "raulgomezvera8@gmail.com";
    /** Correo electrónico del socio 2 para el envío del código OTP. */
    public static String emailSocio2 = "raulgomezvera8@gmail.com";

    /**
     * Genera un código OTP de 4 dígitos, lo envía al correo electrónico del usuario
     * y verifica que el código introducido por consola sea correcto.
     *
     * @author Rubén Jiménez
     * @param correoDestino Dirección de correo electrónico donde se enviará el código OTP.
     * @param s             Objeto Scanner para leer la entrada del usuario por consola.
     * @return true si el código introducido coincide con el generado; false en caso contrario.
     */
    public static boolean verificarDobleFactor(String correoDestino, Scanner s) {
        int otpGenerado = Funciones.generarOTP();
        String asunto = "Código de verificación - FernanGym";
        String cuerpo = "<h2>Verificación en dos pasos</h2>"
                + "<p>Tu código de acceso temporal (OTP) es: <strong>" + otpGenerado + "</strong></p>";

        System.out.println("\nEnviando código de verificación a " + correoDestino + "...");
        Funciones.enviarConGMail(correoDestino, asunto, cuerpo);

        System.out.print("Introduce el código de 4 dígitos enviado a tu correo: ");
        int otpUsuario = s.nextInt();

        if (otpUsuario == otpGenerado) {
            return true;
        } else {
            System.out.println("\nCódigo OTP incorrecto. Acceso denegado.\n");
            return false;
        }
    }

    /**
     * Valida las credenciales de acceso de los usuarios del sistema, gestiona el contador
     * de intentos fallidos, bloquea cuentas tras 3 errores y ejecuta la verificación OTP.
     *
     * @author Rubén Jiménez
     * @param userEntrada Nombre de usuario introducido por consola.
     * @param passEntrada Contraseña introducida por consola.
     * @param s           Objeto Scanner necesario para la verificación en dos pasos.
     * @return Código identificador del perfil (1000 Admin, 100 Entrenador, 1 Socio1, 2 Socio2),
     *         -1 si las credenciales o el código OTP fallan, o -2 si la cuenta está bloqueada.
     */
    public static int validarLogin(String userEntrada, String passEntrada, Scanner s) {
        if (userEntrada.equals(userAdmin) && passEntrada.equals(passAdmin)) {
            if (verificarDobleFactor(emailAdmin, s)) {
                System.out.println("\nBienvenido Admin.");
                return 1000;
            }
            return -1;
        } else if (userEntrada.equals(userEntrenador)) {
            if (bloqueadoEntrenador) {
                System.out.println("\nUsuario Entrenador bloqueado. Contacte con el administrador.\n");
                return -2;
            }
            if (passEntrada.equals(passEntrenador)) {
                if (verificarDobleFactor(emailEntrenador, s)) {
                    intentosEntrenador = 3;
                    System.out.println("\nBienvenido Entrenador.");
                    return 100;
                }
                return -1;
            } else {
                intentosEntrenador--;
                if (intentosEntrenador <= 0) {
                    bloqueadoEntrenador = true;
                    System.out.println("\nHas fallado 3 veces. El usuario Entrenador ha sido bloqueado.\n");
                } else {
                    System.out.println("\nContraseña incorrecta. Te quedan " + intentosEntrenador + " intentos.\n");
                }
                return -1;
            }
        } else if (userEntrada.equals(userSocio1)) {
            if (bloqueadoSocio1) {
                System.out.println("\nUsuario Socio 1 bloqueado. Contacte con el administrador.\n");
                return -2;
            }
            if (passEntrada.equals(passSocio1)) {
                if (verificarDobleFactor(emailSocio1, s)) {
                    intentosSocio1 = 3;
                    System.out.println("\nBienvenido Socio.");
                    return 1;
                }
                return -1;
            } else {
                intentosSocio1--;
                if (intentosSocio1 <= 0) {
                    bloqueadoSocio1 = true;
                    System.out.println("\nHas fallado 3 veces. El usuario Socio 1 ha sido bloqueado.\n");
                } else {
                    System.out.println("\nContraseña incorrecta. Te quedan " + intentosSocio1 + " intentos.\n");
                }
                return -1;
            }
        } else if (userEntrada.equals(userSocio2)) {
            if (bloqueadoSocio2) {
                System.out.println("\nUsuario Socio 2 bloqueado. Contacte con el administrador.\n");
                return -2;
            }
            if (passEntrada.equals(passSocio2)) {
                if (verificarDobleFactor(emailSocio2, s)) {
                    intentosSocio2 = 3;
                    System.out.println("\nBienvenido Socio.");
                    return 2;
                }
                return -1;
            } else {
                intentosSocio2--;
                if (intentosSocio2 <= 0) {
                    bloqueadoSocio2 = true;
                    System.out.println("\nHas fallado 3 veces. El usuario Socio 2 ha sido bloqueado.\n");
                } else {
                    System.out.println("\nContraseña incorrecta. Te quedan " + intentosSocio2 + " intentos.\n");
                }
                return -1;
            }
        } else {
            System.out.println("\nUsuario y/o contraseña incorrectos, inténtelo de nuevo.\n");
            return -1;
        }
    }

    /**
     * Dibuja en consola un gráfico de barras proporcional al porcentaje de ocupación
     * de una clase según sus inscritos y su aforo máximo.
     *
     * @author Raúl Gómez Vera
     * @param inscritos Número de usuarios inscritos actualmente en la clase.
     * @param aforo     Capacidad máxima de alumnos permitidos en la clase.
     */
    public static void mostrarBarraOcupacion(int inscritos, int aforo) {
        int porcentaje = 0;
        if (aforo > 0) {
            porcentaje = (inscritos * 100) / aforo;
        }
        int bloquesLlenos = porcentaje / 10;
        String barra = "[";
        for (int i = 0; i < 10; i++) {
            if (i < bloquesLlenos) {
                barra += "#";
            } else {
                barra += "-";
            }
        }
        barra += "] " + porcentaje + "% (" + inscritos + "/" + aforo + ")";
        System.out.println("Ocupación: " + barra);
    }

    /**
     * Muestra por consola las opciones del menú principal del perfil Socio junto con su saldo.
     *
     * @author Rubén Jiménez
     * @param saldo Saldo actual disponible en la cartera digital del socio.
     */
    public static void mostrarMenuPrincipalSocio(float saldo) {
        System.out.println("Saldo: " + saldo);
        System.out.println("---Menú---");
        System.out.println("1. Mis clases");
        System.out.println("2. Clases");
        System.out.println("3. Cartera digital");
        System.out.println("4. Invita a un amigo");
        System.out.println("5. Configuración");
        System.out.println("6. Cerrar sesión");
    }

    /**
     * Muestra el listado de las clases en las que está inscrito un socio y el tipo de plaza.
     *
     * @author Rubén Jiménez
     * @param c1 Nombre de la primera clase inscrita.
     * @param t1 Tipo de plaza reservada en la primera clase (Común o VIP).
     * @param c2 Nombre de la segunda clase inscrita.
     * @param t2 Tipo de plaza reservada en la segunda clase (Común o VIP).
     * @param c3 Nombre de la tercera clase inscrita.
     * @param t3 Tipo de plaza reservada en la tercera clase (Común o VIP).
     */
    public static void mostrarMisClases(String c1, String t1, String c2, String t2, String c3, String t3) {
        System.out.println("---Mis clases---");
        System.out.println("Seleccione una clase para cancelar la inscripcion (o 4 para salir)");
        System.out.println("1. " + c1 + (c1.equals("") ? "" : " (Plaza " + t1 + ")"));
        System.out.println("2. " + c2 + (c2.equals("") ? "" : " (Plaza " + t2 + ")"));
        System.out.println("3. " + c3 + (c3.equals("") ? "" : " (Plaza " + t3 + ")"));
        System.out.println("4. Salir");
    }

    /**
     * Gestiona el submenú de cartera digital permitiendo consultar, añadir o retirar saldo.
     *
     * @author Rubén Jiménez
     * @param saldo Saldo actual del usuario antes de operar.
     * @param s     Objeto Scanner para leer la opción elegida y la cantidad monetaria.
     * @return El saldo actualizado tras realizar las operaciones.
     */
    public static float gestionarCartera(float saldo, Scanner s) {
        int menuCartera = 0;
        do {
            System.out.println("Saldo: " + saldo);
            System.out.println("1. Añadir saldo");
            System.out.println("2. Retirar saldo");
            System.out.println("3. Salir");
            menuCartera = s.nextInt();

            switch (menuCartera) {
                case 1 -> {
                    System.out.println("¿Cuánto quiere añadir?");
                    float aniadir = s.nextFloat();
                    if (aniadir > 0) {
                        saldo += aniadir;
                    } else {
                        System.out.println("La cantidad debe ser mayor que 0.");
                    }
                }
                case 2 -> {
                    System.out.println("¿Cuánto quiere retirar?");
                    float retirar = s.nextFloat();
                    if (retirar > 0 && retirar <= saldo) {
                        saldo -= retirar;
                    } else {
                        System.out.println("Cantidad no válida o saldo insuficiente.");
                    }
                }
                case 3 -> {
                }
                default -> System.out.println("Número no válido");
            }
        } while (menuCartera != 3);
        return saldo;
    }

    /**
     * Permite consultar la lista de amigos referidos por correo y añadir nuevos contactos.
     *
     * @author Rubén Jiménez
     * @param amigos Cadena de texto con los correos electrónicos acumulados.
     * @param s      Objeto Scanner para leer la opción y el correo del amigo.
     * @return La cadena de amigos actualizada con los nuevos correos añadidos.
     */
    public static String gestionarAmigos(String amigos, Scanner s) {
        int menuAmigo = 0;
        do {
            System.out.println("---Amigos---");
            System.out.println("1. Ver amigos");
            System.out.println("2. Añadir amigo");
            System.out.println("3. Salir");
            menuAmigo = s.nextInt();

            switch (menuAmigo) {
                case 1 -> System.out.println(amigos);
                case 2 -> {
                    System.out.println("Escribe el correo de tu amigo: ");
                    String correoAmigo = s.next();
                    amigos += correoAmigo + "\n";
                }
                case 3 -> {
                }
                default -> System.out.println("Número no válido");
            }
        } while (menuAmigo != 3);
        return amigos;
    }

    /**
     * Muestra por consola el menú principal del perfil Entrenador junto con su saldo.
     *
     * @author Rubén Jiménez
     * @param saldo Saldo acumulado por el entrenador.
     */
    public static void mostrarMenuPrincipalEntrenador(float saldo) {
        System.out.println("Saldo: " + saldo);
        System.out.println("---Menú---");
        System.out.println("1. Mis clases");
        System.out.println("2. Cartera digital");
        System.out.println("3. Configuración");
        System.out.println("4. Cerrar sesión");
    }

    /**
     * Muestra por consola el menú principal del perfil Administrador junto con su saldo.
     *
     * @author Rubén Jiménez
     * @param saldo Saldo acumulado por el administrador en concepto de gestión.
     */
    public static void mostrarMenuPrincipalAdmin(float saldo) {
        System.out.println("Saldo: " + saldo);
        System.out.println("---Menú---");
        System.out.println("1. Gestionar usuarios");
        System.out.println("2. Gestionar clases");
        System.out.println("3. Cartera digital");
        System.out.println("4. Configuración");
        System.out.println("5. Cerrar sesión");
    }

    /**
     * Muestra por consola la vista detallada de las 3 clases disponibles en la plataforma,
     * incluyendo descripción, categoría, fecha, hora, sala, barra de ocupación y precios.
     *
     * @author Rubén Jiménez
     * @param n1    Nombre de la clase 1.
     * @param desc1 Descripción de la clase 1.
     * @param cat1  Categoría deportiva de la clase 1.
     * @param f1    Fecha de celebración de la clase 1.
     * @param h1    Hora de inicio de la clase 1.
     * @param sala1 Número de sala asignada a la clase 1.
     * @param af1   Aforo máximo de la clase 1.
     * @param ins1  Número actual de inscritos en la clase 1.
     * @param dpc1  Descripción de la plaza común de la clase 1.
     * @param pc1   Plazas comunes disponibles en la clase 1.
     * @param dpv1  Descripción de la plaza VIP de la clase 1.
     * @param pv1   Plazas VIP disponibles en la clase 1.
     * @param ppc1  Precio de la plaza común de la clase 1.
     * @param ppv1  Precio de la plaza VIP de la clase 1.
     * @param n2    Nombre de la clase 2.
     * @param desc2 Descripción de la clase 2.
     * @param cat2  Categoría deportiva de la clase 2.
     * @param f2    Fecha de celebración de la clase 2.
     * @param h2    Hora de inicio de la clase 2.
     * @param sala2 Número de sala asignada a la clase 2.
     * @param af2   Aforo máximo de la clase 2.
     * @param ins2  Número actual de inscritos en la clase 2.
     * @param dpc2  Descripción de la plaza común de la clase 2.
     * @param pc2   Plazas comunes disponibles en la clase 2.
     * @param dpv2  Descripción de la plaza VIP de la clase 2.
     * @param pv2   Plazas VIP disponibles en la clase 2.
     * @param ppc2  Precio de la plaza común de la clase 2.
     * @param ppv2  Precio de la plaza VIP de la clase 2.
     * @param n3    Nombre de la clase 3.
     * @param desc3 Descripción de la clase 3.
     * @param cat3  Categoría deportiva de la clase 3.
     * @param f3    Fecha de celebración de la clase 3.
     * @param h3    Hora de inicio de la clase 3.
     * @param sala3 Número de sala asignada a la clase 3.
     * @param af3   Aforo máximo de la clase 3.
     * @param ins3  Número actual de inscritos en la clase 3.
     * @param dpc3  Descripción de la plaza común de la clase 3.
     * @param pc3   Plazas comunes disponibles en la clase 3.
     * @param dpv3  Descripción de la plaza VIP de la clase 3.
     * @param pv3   Plazas VIP disponibles en la clase 3.
     * @param ppc3  Precio de la plaza común de la clase 3.
     * @param ppv3  Precio de la plaza VIP de la clase 3.
     */
    public static void mostrarClasesDetalladas(
            String n1, String desc1, String cat1, String f1, String h1, int sala1, int af1, int ins1, String dpc1, int pc1, String dpv1, int pv1, float ppc1, float ppv1,
            String n2, String desc2, String cat2, String f2, String h2, int sala2, int af2, int ins2, String dpc2, int pc2, String dpv2, int pv2, float ppc2, float ppv2,
            String n3, String desc3, String cat3, String f3, String h3, int sala3, int af3, int ins3, String dpc3, int pc3, String dpv3, int pv3, float ppc3, float ppv3) {

        System.out.println("\n1. " + n1 + " (" + cat1 + ")\nDescripción: " + desc1 + "\nFecha: " + f1 + "\nHora: " + h1 + "\nSala: " + sala1);
        mostrarBarraOcupacion(ins1, af1);
        System.out.println("Plazas comunes (" + dpc1 + "): " + pc1 + " | Precio: " + ppc1 + "\nPlazas VIP (" + dpv1 + "): " + pv1 + " | Precio: " + ppv1);

        System.out.println("\n2. " + n2 + " (" + cat2 + ")\nDescripción: " + desc2 + "\nFecha: " + f2 + "\nHora: " + h2 + "\nSala: " + sala2);
        mostrarBarraOcupacion(ins2, af2);
        System.out.println("Plazas comunes (" + dpc2 + "): " + pc2 + " | Precio: " + ppc2 + "\nPlazas VIP (" + dpv2 + "): " + pv2 + " | Precio: " + ppv2);

        System.out.println("\n3. " + n3 + " (" + cat3 + ")\nDescripción: " + desc3 + "\nFecha: " + f3 + "\nHora: " + h3 + "\nSala: " + sala3);
        mostrarBarraOcupacion(ins3, af3);
        System.out.println("Plazas comunes (" + dpc3 + "): " + pc3 + " | Precio: " + ppc3 + "\nPlazas VIP (" + dpv3 + "): " + pv3 + " | Precio: " + ppv3);
    }

    /**
     * Método principal que inicia la aplicación FernanGym.
     * Gestiona el bucle de autenticación y redirige a cada usuario a su menú
     * correspondiente (Socio 1, Socio 2, Entrenador o Administrador).
     *
     * @author Raúl Gómez Vera
     * @author Rubén Jiménez
     * @param args Argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int validacion = -1;

        // Variables clase 1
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
        boolean creadaPorEntrenadorC1 = false;

        // Variables clase 2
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
        boolean creadaPorEntrenadorC2 = false;

        // Variables clase 3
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
        boolean creadaPorEntrenadorC3 = false;

        // Variables socio1
        float saldoSocio1 = 100f;
        String amigosSocio1 = "";
        String nombreClase1Socio1 = "";
        String tipoPlaza1Socio1 = "";
        String nombreClase2Socio1 = "";
        String tipoPlaza2Socio1 = "";
        String nombreClase3Socio1 = "";
        String tipoPlaza3Socio1 = "";

        // Variables socio2
        float saldoSocio2 = 100f;
        String amigosSocio2 = "";
        String nombreClase1Socio2 = "";
        String tipoPlaza1Socio2 = "";
        String nombreClase2Socio2 = "";
        String tipoPlaza2Socio2 = "";
        String nombreClase3Socio2 = "";
        String tipoPlaza3Socio2 = "";

        // Variables Entrenador
        float saldoEntrenador = 0f;

        // Variables Admin
        float saldoAdmin = 0f;

        String userEntrada = "";
        String passEntrada = "";

        do {
            System.out.println("Introduzca su usuario: ");
            userEntrada = s.next();
            System.out.println("Introduzca su contraseña: ");
            passEntrada = s.next();

            validacion = validarLogin(userEntrada, passEntrada, s);

            switch (validacion) {
                case 1 -> {
                    int menuSocio = 0;
                    do {
                        mostrarMenuPrincipalSocio(saldoSocio1);
                        menuSocio = s.nextInt();

                        switch (menuSocio) {
                            case 1 -> {
                                mostrarMisClases(nombreClase1Socio1, tipoPlaza1Socio1, nombreClase2Socio1, tipoPlaza2Socio1, nombreClase3Socio1, tipoPlaza3Socio1);
                                int cancelarClaseSocio1 = s.nextInt();

                                switch (cancelarClaseSocio1) {
                                    case 1 -> {
                                        if (!nombreClase1Socio1.equals("")) {
                                            if (nombreClase1Socio1.equals(nombreClase1)) {
                                                inscritosClase1--;
                                                if (tipoPlaza1Socio1.equals("Común")) {
                                                    plazasComunesC1++;
                                                    saldoSocio1 += precioPlazasComunesC1;
                                                    saldoEntrenador -= precioPlazasComunesC1 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC1 * 0.1f;
                                                } else {
                                                    plazasVipC1++;
                                                    saldoSocio1 += precioPlazasVipC1;
                                                    saldoEntrenador -= precioPlazasVipC1 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC1 * 0.1f;
                                                }
                                            } else if (nombreClase1Socio1.equals(nombreClase2)) {
                                                inscritosClase2--;
                                                if (tipoPlaza1Socio1.equals("Común")) {
                                                    plazasComunesC2++;
                                                    saldoSocio1 += precioPlazasComunesC2;
                                                    saldoEntrenador -= precioPlazasComunesC2 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC2 * 0.1f;
                                                } else {
                                                    plazasVipC2++;
                                                    saldoSocio1 += precioPlazasVipC2;
                                                    saldoEntrenador -= precioPlazasVipC2 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC2 * 0.1f;
                                                }
                                            } else if (nombreClase1Socio1.equals(nombreClase3)) {
                                                inscritosClase3--;
                                                if (tipoPlaza1Socio1.equals("Común")) {
                                                    plazasComunesC3++;
                                                    saldoSocio1 += precioPlazasComunesC3;
                                                    saldoEntrenador -= precioPlazasComunesC3 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC3 * 0.1f;
                                                } else {
                                                    plazasVipC3++;
                                                    saldoSocio1 += precioPlazasVipC3;
                                                    saldoEntrenador -= precioPlazasVipC3 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC3 * 0.1f;
                                                }
                                            }
                                            nombreClase1Socio1 = "";
                                            tipoPlaza1Socio1 = "";
                                            System.out.println("Inscripción cancelada e importe devuelto.");
                                        } else {
                                            System.out.println("Ese hueco está vacío.");
                                        }
                                    }
                                    case 2 -> {
                                        if (!nombreClase2Socio1.equals("")) {
                                            if (nombreClase2Socio1.equals(nombreClase1)) {
                                                inscritosClase1--;
                                                if (tipoPlaza2Socio1.equals("Común")) {
                                                    plazasComunesC1++;
                                                    saldoSocio1 += precioPlazasComunesC1;
                                                    saldoEntrenador -= precioPlazasComunesC1 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC1 * 0.1f;
                                                } else {
                                                    plazasVipC1++;
                                                    saldoSocio1 += precioPlazasVipC1;
                                                    saldoEntrenador -= precioPlazasVipC1 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC1 * 0.1f;
                                                }
                                            } else if (nombreClase2Socio1.equals(nombreClase2)) {
                                                inscritosClase2--;
                                                if (tipoPlaza2Socio1.equals("Común")) {
                                                    plazasComunesC2++;
                                                    saldoSocio1 += precioPlazasComunesC2;
                                                    saldoEntrenador -= precioPlazasComunesC2 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC2 * 0.1f;
                                                } else {
                                                    plazasVipC2++;
                                                    saldoSocio1 += precioPlazasVipC2;
                                                    saldoEntrenador -= precioPlazasVipC2 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC2 * 0.1f;
                                                }
                                            } else if (nombreClase2Socio1.equals(nombreClase3)) {
                                                inscritosClase3--;
                                                if (tipoPlaza2Socio1.equals("Común")) {
                                                    plazasComunesC3++;
                                                    saldoSocio1 += precioPlazasComunesC3;
                                                    saldoEntrenador -= precioPlazasComunesC3 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC3 * 0.1f;
                                                } else {
                                                    plazasVipC3++;
                                                    saldoSocio1 += precioPlazasVipC3;
                                                    saldoEntrenador -= precioPlazasVipC3 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC3 * 0.1f;
                                                }
                                            }
                                            nombreClase2Socio1 = "";
                                            tipoPlaza2Socio1 = "";
                                            System.out.println("Inscripción cancelada e importe devuelto.");
                                        } else {
                                            System.out.println("Ese hueco está vacío.");
                                        }
                                    }
                                    case 3 -> {
                                        if (!nombreClase3Socio1.equals("")) {
                                            if (nombreClase3Socio1.equals(nombreClase1)) {
                                                inscritosClase1--;
                                                if (tipoPlaza3Socio1.equals("Común")) {
                                                    plazasComunesC1++;
                                                    saldoSocio1 += precioPlazasComunesC1;
                                                    saldoEntrenador -= precioPlazasComunesC1 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC1 * 0.1f;
                                                } else {
                                                    plazasVipC1++;
                                                    saldoSocio1 += precioPlazasVipC1;
                                                    saldoEntrenador -= precioPlazasVipC1 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC1 * 0.1f;
                                                }
                                            } else if (nombreClase3Socio1.equals(nombreClase2)) {
                                                inscritosClase2--;
                                                if (tipoPlaza3Socio1.equals("Común")) {
                                                    plazasComunesC2++;
                                                    saldoSocio1 += precioPlazasComunesC2;
                                                    saldoEntrenador -= precioPlazasComunesC2 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC2 * 0.1f;
                                                } else {
                                                    plazasVipC2++;
                                                    saldoSocio1 += precioPlazasVipC2;
                                                    saldoEntrenador -= precioPlazasVipC2 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC2 * 0.1f;
                                                }
                                            } else if (nombreClase3Socio1.equals(nombreClase3)) {
                                                inscritosClase3--;
                                                if (tipoPlaza3Socio1.equals("Común")) {
                                                    plazasComunesC3++;
                                                    saldoSocio1 += precioPlazasComunesC3;
                                                    saldoEntrenador -= precioPlazasComunesC3 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC3 * 0.1f;
                                                } else {
                                                    plazasVipC3++;
                                                    saldoSocio1 += precioPlazasVipC3;
                                                    saldoEntrenador -= precioPlazasVipC3 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC3 * 0.1f;
                                                }
                                            }
                                            nombreClase3Socio1 = "";
                                            tipoPlaza3Socio1 = "";
                                            System.out.println("Inscripción cancelada e importe devuelto.");
                                        } else {
                                            System.out.println("Ese hueco está vacío.");
                                        }
                                    }
                                    case 4 -> {
                                    }
                                    default -> System.out.println("La clase no existe.");
                                }
                            }
                            case 2 -> {
                                int menuClasesSocio1 = 0;
                                do {
                                    System.out.println("---Clases---");
                                    System.out.println("¿A cuál te quieres inscribir?");
                                    mostrarClasesDetalladas(
                                            nombreClase1, descripcionClase1, categoriaClase1, fechaClase1, horaClase1, salaClase1, aforoClase1, inscritosClase1, descripcionPlazaComunC1, plazasComunesC1, descripcionPlazaVipC1, plazasVipC1, precioPlazasComunesC1, precioPlazasVipC1,
                                            nombreClase2, descripcionClase2, categoriaClase2, fechaClase2, horaClase2, salaClase2, aforoClase2, inscritosClase2, descripcionPlazaComunC2, plazasComunesC2, descripcionPlazaVipC2, plazasVipC2, precioPlazasComunesC2, precioPlazasVipC2,
                                            nombreClase3, descripcionClase3, categoriaClase3, fechaClase3, horaClase3, salaClase3, aforoClase3, inscritosClase3, descripcionPlazaComunC3, plazasComunesC3, descripcionPlazaVipC3, plazasVipC3, precioPlazasComunesC3, precioPlazasVipC3);
                                    System.out.println("4. Salir");
                                    menuClasesSocio1 = s.nextInt();

                                    switch (menuClasesSocio1) {
                                        case 1 -> {
                                            if (nombreClase1.equals("")) {
                                                System.out.println("Esta clase aún no ha sido creada.");
                                            } else if (nombreClase1Socio1.equals(nombreClase1) || nombreClase2Socio1.equals(nombreClase1) || nombreClase3Socio1.equals(nombreClase1)) {
                                                System.out.println("Ya estás inscrito en esta clase.");
                                            } else if (inscritosClase1 >= aforoClase1) {
                                                System.out.println("La clase está completa.");
                                            } else {
                                                System.out.println("Elige tipo de plaza: 1. Común (" + precioPlazasComunesC1 + "€) | 2. VIP (" + precioPlazasVipC1 + "€)");
                                                int tipoPlaza = s.nextInt();
                                                if (tipoPlaza == 1 && plazasComunesC1 > 0 && saldoSocio1 >= precioPlazasComunesC1) {
                                                    if (nombreClase1Socio1.equals("")) {
                                                        nombreClase1Socio1 = nombreClase1;
                                                        tipoPlaza1Socio1 = "Común";
                                                    } else if (nombreClase2Socio1.equals("")) {
                                                        nombreClase2Socio1 = nombreClase1;
                                                        tipoPlaza2Socio1 = "Común";
                                                    } else if (nombreClase3Socio1.equals("")) {
                                                        nombreClase3Socio1 = nombreClase1;
                                                        tipoPlaza3Socio1 = "Común";
                                                    } else {
                                                        System.out.println("Ya tienes el máximo de 3 clases.");
                                                        break;
                                                    }
                                                    saldoSocio1 -= precioPlazasComunesC1;
                                                    saldoEntrenador += precioPlazasComunesC1 * 0.9f;
                                                    saldoAdmin += precioPlazasComunesC1 * 0.1f;
                                                    plazasComunesC1--;
                                                    inscritosClase1++;
                                                    System.out.println("Inscripción realizada en plaza Común.");
                                                } else if (tipoPlaza == 2 && plazasVipC1 > 0 && saldoSocio1 >= precioPlazasVipC1) {
                                                    if (nombreClase1Socio1.equals("")) {
                                                        nombreClase1Socio1 = nombreClase1;
                                                        tipoPlaza1Socio1 = "VIP";
                                                    } else if (nombreClase2Socio1.equals("")) {
                                                        nombreClase2Socio1 = nombreClase1;
                                                        tipoPlaza2Socio1 = "VIP";
                                                    } else if (nombreClase3Socio1.equals("")) {
                                                        nombreClase3Socio1 = nombreClase1;
                                                        tipoPlaza3Socio1 = "VIP";
                                                    } else {
                                                        System.out.println("Ya tienes el máximo de 3 clases.");
                                                        break;
                                                    }
                                                    saldoSocio1 -= precioPlazasVipC1;
                                                    saldoEntrenador += precioPlazasVipC1 * 0.9f;
                                                    saldoAdmin += precioPlazasVipC1 * 0.1f;
                                                    plazasVipC1--;
                                                    inscritosClase1++;
                                                    System.out.println("Inscripción realizada en plaza VIP.");
                                                } else {
                                                    System.out.println("No hay plazas de ese tipo disponibles o no tienes saldo suficiente.");
                                                }
                                            }
                                        }
                                        case 2 -> {
                                            if (nombreClase2.equals("")) {
                                                System.out.println("Esta clase aún no ha sido creada.");
                                            } else if (nombreClase1Socio1.equals(nombreClase2) || nombreClase2Socio1.equals(nombreClase2) || nombreClase3Socio1.equals(nombreClase2)) {
                                                System.out.println("Ya estás inscrito en esta clase.");
                                            } else if (inscritosClase2 >= aforoClase2) {
                                                System.out.println("La clase está completa.");
                                            } else {
                                                System.out.println("Elige tipo de plaza: 1. Común (" + precioPlazasComunesC2 + "€) | 2. VIP (" + precioPlazasVipC2 + "€)");
                                                int tipoPlaza = s.nextInt();
                                                if (tipoPlaza == 1 && plazasComunesC2 > 0 && saldoSocio1 >= precioPlazasComunesC2) {
                                                    if (nombreClase1Socio1.equals("")) {
                                                        nombreClase1Socio1 = nombreClase2;
                                                        tipoPlaza1Socio1 = "Común";
                                                    } else if (nombreClase2Socio1.equals("")) {
                                                        nombreClase2Socio1 = nombreClase2;
                                                        tipoPlaza2Socio1 = "Común";
                                                    } else if (nombreClase3Socio1.equals("")) {
                                                        nombreClase3Socio1 = nombreClase2;
                                                        tipoPlaza3Socio1 = "Común";
                                                    } else {
                                                        System.out.println("Ya tienes el máximo de 3 clases.");
                                                        break;
                                                    }
                                                    saldoSocio1 -= precioPlazasComunesC2;
                                                    saldoEntrenador += precioPlazasComunesC2 * 0.9f;
                                                    saldoAdmin += precioPlazasComunesC2 * 0.1f;
                                                    plazasComunesC2--;
                                                    inscritosClase2++;
                                                    System.out.println("Inscripción realizada en plaza Común.");
                                                } else if (tipoPlaza == 2 && plazasVipC2 > 0 && saldoSocio1 >= precioPlazasVipC2) {
                                                    if (nombreClase1Socio1.equals("")) {
                                                        nombreClase1Socio1 = nombreClase2;
                                                        tipoPlaza1Socio1 = "VIP";
                                                    } else if (nombreClase2Socio1.equals("")) {
                                                        nombreClase2Socio1 = nombreClase2;
                                                        tipoPlaza2Socio1 = "VIP";
                                                    } else if (nombreClase3Socio1.equals("")) {
                                                        nombreClase3Socio1 = nombreClase2;
                                                        tipoPlaza3Socio1 = "VIP";
                                                    } else {
                                                        System.out.println("Ya tienes el máximo de 3 clases.");
                                                        break;
                                                    }
                                                    saldoSocio1 -= precioPlazasVipC2;
                                                    saldoEntrenador += precioPlazasVipC2 * 0.9f;
                                                    saldoAdmin += precioPlazasVipC2 * 0.1f;
                                                    plazasVipC2--;
                                                    inscritosClase2++;
                                                    System.out.println("Inscripción realizada en plaza VIP.");
                                                } else {
                                                    System.out.println("No hay plazas de ese tipo disponibles o no tienes saldo suficiente.");
                                                }
                                            }
                                        }
                                        case 3 -> {
                                            if (nombreClase3.equals("")) {
                                                System.out.println("Esta clase aún no ha sido creada.");
                                            } else if (nombreClase1Socio1.equals(nombreClase3) || nombreClase2Socio1.equals(nombreClase3) || nombreClase3Socio1.equals(nombreClase3)) {
                                                System.out.println("Ya estás inscrito en esta clase.");
                                            } else if (inscritosClase3 >= aforoClase3) {
                                                System.out.println("La clase está completa.");
                                            } else {
                                                System.out.println("Elige tipo de plaza: 1. Común (" + precioPlazasComunesC3 + "€) | 2. VIP (" + precioPlazasVipC3 + "€)");
                                                int tipoPlaza = s.nextInt();
                                                if (tipoPlaza == 1 && plazasComunesC3 > 0 && saldoSocio1 >= precioPlazasComunesC3) {
                                                    if (nombreClase1Socio1.equals("")) {
                                                        nombreClase1Socio1 = nombreClase3;
                                                        tipoPlaza1Socio1 = "Común";
                                                    } else if (nombreClase2Socio1.equals("")) {
                                                        nombreClase2Socio1 = nombreClase3;
                                                        tipoPlaza2Socio1 = "Común";
                                                    } else if (nombreClase3Socio1.equals("")) {
                                                        nombreClase3Socio1 = nombreClase3;
                                                        tipoPlaza3Socio1 = "Común";
                                                    } else {
                                                        System.out.println("Ya tienes el máximo de 3 clases.");
                                                        break;
                                                    }
                                                    saldoSocio1 -= precioPlazasComunesC3;
                                                    saldoEntrenador += precioPlazasComunesC3 * 0.9f;
                                                    saldoAdmin += precioPlazasComunesC3 * 0.1f;
                                                    plazasComunesC3--;
                                                    inscritosClase3++;
                                                    System.out.println("Inscripción realizada en plaza Común.");
                                                } else if (tipoPlaza == 2 && plazasVipC3 > 0 && saldoSocio1 >= precioPlazasVipC3) {
                                                    if (nombreClase1Socio1.equals("")) {
                                                        nombreClase1Socio1 = nombreClase3;
                                                        tipoPlaza1Socio1 = "VIP";
                                                    } else if (nombreClase2Socio1.equals("")) {
                                                        nombreClase2Socio1 = nombreClase3;
                                                        tipoPlaza2Socio1 = "VIP";
                                                    } else if (nombreClase3Socio1.equals("")) {
                                                        nombreClase3Socio1 = nombreClase3;
                                                        tipoPlaza3Socio1 = "VIP";
                                                    } else {
                                                        System.out.println("Ya tienes el máximo de 3 clases.");
                                                        break;
                                                    }
                                                    saldoSocio1 -= precioPlazasVipC3;
                                                    saldoEntrenador += precioPlazasVipC3 * 0.9f;
                                                    saldoAdmin += precioPlazasVipC3 * 0.1f;
                                                    plazasVipC3--;
                                                    inscritosClase3++;
                                                    System.out.println("Inscripción realizada en plaza VIP.");
                                                } else {
                                                    System.out.println("No hay plazas de ese tipo disponibles o no tienes saldo suficiente.");
                                                }
                                            }
                                        }
                                        case 4 -> {
                                        }
                                        default -> System.out.println("Ese número no está en el menú");
                                    }
                                } while (menuClasesSocio1 != 4);
                            }
                            case 3 -> saldoSocio1 = gestionarCartera(saldoSocio1, s);
                            case 4 -> amigosSocio1 = gestionarAmigos(amigosSocio1, s);
                            case 5 -> {
                                System.out.println("---Configuración---");
                                System.out.println("Introduce tu contraseña actual para continuar: ");
                                String passActual = s.next();
                                if (passActual.equals(passSocio1)) {
                                    System.out.println("Introduce el nuevo nombre de usuario: ");
                                    userSocio1 = s.next();
                                    System.out.println("Introduce la nueva contraseña: ");
                                    passSocio1 = s.next();
                                    System.out.println("Datos actualizados correctamente.");
                                } else {
                                    System.out.println("Contraseña actual incorrecta.");
                                }
                            }
                            case 6 -> System.out.println("Hasta pronto");
                            default -> System.out.println("Ese número no está en el menú.");
                        }

                    } while (menuSocio != 6);
                }

                // Comentario menuSocio
                case 2 -> {
                    int menuSocio = 0;
                    do {
                        mostrarMenuPrincipalSocio(saldoSocio2);
                        menuSocio = s.nextInt();

                        switch (menuSocio) {
                            case 1 -> {
                                mostrarMisClases(nombreClase1Socio2, tipoPlaza1Socio2, nombreClase2Socio2, tipoPlaza2Socio2, nombreClase3Socio2, tipoPlaza3Socio2);
                                int cancelarClaseSocio2 = s.nextInt();

                                switch (cancelarClaseSocio2) {
                                    case 1 -> {
                                        if (!nombreClase1Socio2.equals("")) {
                                            if (nombreClase1Socio2.equals(nombreClase1)) {
                                                inscritosClase1--;
                                                if (tipoPlaza1Socio2.equals("Común")) {
                                                    plazasComunesC1++;
                                                    saldoSocio2 += precioPlazasComunesC1;
                                                    saldoEntrenador -= precioPlazasComunesC1 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC1 * 0.1f;
                                                } else {
                                                    plazasVipC1++;
                                                    saldoSocio2 += precioPlazasVipC1;
                                                    saldoEntrenador -= precioPlazasVipC1 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC1 * 0.1f;
                                                }
                                            } else if (nombreClase1Socio2.equals(nombreClase2)) {
                                                inscritosClase2--;
                                                if (tipoPlaza1Socio2.equals("Común")) {
                                                    plazasComunesC2++;
                                                    saldoSocio2 += precioPlazasComunesC2;
                                                    saldoEntrenador -= precioPlazasComunesC2 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC2 * 0.1f;
                                                } else {
                                                    plazasVipC2++;
                                                    saldoSocio2 += precioPlazasVipC2;
                                                    saldoEntrenador -= precioPlazasVipC2 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC2 * 0.1f;
                                                }
                                            } else if (nombreClase1Socio2.equals(nombreClase3)) {
                                                inscritosClase3--;
                                                if (tipoPlaza1Socio2.equals("Común")) {
                                                    plazasComunesC3++;
                                                    saldoSocio2 += precioPlazasComunesC3;
                                                    saldoEntrenador -= precioPlazasComunesC3 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC3 * 0.1f;
                                                } else {
                                                    plazasVipC3++;
                                                    saldoSocio2 += precioPlazasVipC3;
                                                    saldoEntrenador -= precioPlazasVipC3 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC3 * 0.1f;
                                                }
                                            }
                                            nombreClase1Socio2 = "";
                                            tipoPlaza1Socio2 = "";
                                            System.out.println("Inscripción cancelada e importe devuelto.");
                                        } else {
                                            System.out.println("Ese hueco está vacío.");
                                        }
                                    }
                                    case 2 -> {
                                        if (!nombreClase2Socio2.equals("")) {
                                            if (nombreClase2Socio2.equals(nombreClase1)) {
                                                inscritosClase1--;
                                                if (tipoPlaza2Socio2.equals("Común")) {
                                                    plazasComunesC1++;
                                                    saldoSocio2 += precioPlazasComunesC1;
                                                    saldoEntrenador -= precioPlazasComunesC1 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC1 * 0.1f;
                                                } else {
                                                    plazasVipC1++;
                                                    saldoSocio2 += precioPlazasVipC1;
                                                    saldoEntrenador -= precioPlazasVipC1 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC1 * 0.1f;
                                                }
                                            } else if (nombreClase2Socio2.equals(nombreClase2)) {
                                                inscritosClase2--;
                                                if (tipoPlaza2Socio2.equals("Común")) {
                                                    plazasComunesC2++;
                                                    saldoSocio2 += precioPlazasComunesC2;
                                                    saldoEntrenador -= precioPlazasComunesC2 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC2 * 0.1f;
                                                } else {
                                                    plazasVipC2++;
                                                    saldoSocio2 += precioPlazasVipC2;
                                                    saldoEntrenador -= precioPlazasVipC2 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC2 * 0.1f;
                                                }
                                            } else if (nombreClase2Socio2.equals(nombreClase3)) {
                                                inscritosClase3--;
                                                if (tipoPlaza2Socio2.equals("Común")) {
                                                    plazasComunesC3++;
                                                    saldoSocio2 += precioPlazasComunesC3;
                                                    saldoEntrenador -= precioPlazasComunesC3 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC3 * 0.1f;
                                                } else {
                                                    plazasVipC3++;
                                                    saldoSocio2 += precioPlazasVipC3;
                                                    saldoEntrenador -= precioPlazasVipC3 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC3 * 0.1f;
                                                }
                                            }
                                            nombreClase2Socio2 = "";
                                            tipoPlaza2Socio2 = "";
                                            System.out.println("Inscripción cancelada e importe devuelto.");
                                        } else {
                                            System.out.println("Ese hueco está vacío.");
                                        }
                                    }
                                    case 3 -> {
                                        if (!nombreClase3Socio2.equals("")) {
                                            if (nombreClase3Socio2.equals(nombreClase1)) {
                                                inscritosClase1--;
                                                if (tipoPlaza3Socio2.equals("Común")) {
                                                    plazasComunesC1++;
                                                    saldoSocio2 += precioPlazasComunesC1;
                                                    saldoEntrenador -= precioPlazasComunesC1 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC1 * 0.1f;
                                                } else {
                                                    plazasVipC1++;
                                                    saldoSocio2 += precioPlazasVipC1;
                                                    saldoEntrenador -= precioPlazasVipC1 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC1 * 0.1f;
                                                }
                                            } else if (nombreClase3Socio2.equals(nombreClase2)) {
                                                inscritosClase2--;
                                                if (tipoPlaza3Socio2.equals("Común")) {
                                                    plazasComunesC2++;
                                                    saldoSocio2 += precioPlazasComunesC2;
                                                    saldoEntrenador -= precioPlazasComunesC2 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC2 * 0.1f;
                                                } else {
                                                    plazasVipC2++;
                                                    saldoSocio2 += precioPlazasVipC2;
                                                    saldoEntrenador -= precioPlazasVipC2 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC2 * 0.1f;
                                                }
                                            } else if (nombreClase3Socio2.equals(nombreClase3)) {
                                                inscritosClase3--;
                                                if (tipoPlaza3Socio2.equals("Común")) {
                                                    plazasComunesC3++;
                                                    saldoSocio2 += precioPlazasComunesC3;
                                                    saldoEntrenador -= precioPlazasComunesC3 * 0.9f;
                                                    saldoAdmin -= precioPlazasComunesC3 * 0.1f;
                                                } else {
                                                    plazasVipC3++;
                                                    saldoSocio2 += precioPlazasVipC3;
                                                    saldoEntrenador -= precioPlazasVipC3 * 0.9f;
                                                    saldoAdmin -= precioPlazasVipC3 * 0.1f;
                                                }
                                            }
                                            nombreClase3Socio2 = "";
                                            tipoPlaza3Socio2 = "";
                                            System.out.println("Inscripción cancelada e importe devuelto.");
                                        } else {
                                            System.out.println("Ese hueco está vacío.");
                                        }
                                    }
                                    case 4 -> {
                                    }
                                    default -> System.out.println("La clase no existe.");
                                }
                            }
                            case 2 -> {
                                int menuClasesSocio2 = 0;
                                do {
                                    System.out.println("---Clases---");
                                    System.out.println("¿A cuál te quieres inscribir?");
                                    mostrarClasesDetalladas(
                                            nombreClase1, descripcionClase1, categoriaClase1, fechaClase1, horaClase1, salaClase1, aforoClase1, inscritosClase1, descripcionPlazaComunC1, plazasComunesC1, descripcionPlazaVipC1, plazasVipC1, precioPlazasComunesC1, precioPlazasVipC1,
                                            nombreClase2, descripcionClase2, categoriaClase2, fechaClase2, horaClase2, salaClase2, aforoClase2, inscritosClase2, descripcionPlazaComunC2, plazasComunesC2, descripcionPlazaVipC2, plazasVipC2, precioPlazasComunesC2, precioPlazasVipC2,
                                            nombreClase3, descripcionClase3, categoriaClase3, fechaClase3, horaClase3, salaClase3, aforoClase3, inscritosClase3, descripcionPlazaComunC3, plazasComunesC3, descripcionPlazaVipC3, plazasVipC3, precioPlazasComunesC3, precioPlazasVipC3);
                                    System.out.println("4. Salir");
                                    menuClasesSocio2 = s.nextInt();

                                    switch (menuClasesSocio2) {
                                        case 1 -> {
                                            if (nombreClase1.equals("")) {
                                                System.out.println("Esta clase aún no ha sido creada.");
                                            } else if (nombreClase1Socio2.equals(nombreClase1) || nombreClase2Socio2.equals(nombreClase1) || nombreClase3Socio2.equals(nombreClase1)) {
                                                System.out.println("Ya estás inscrito en esta clase.");
                                            } else if (inscritosClase1 >= aforoClase1) {
                                                System.out.println("La clase está completa.");
                                            } else {
                                                System.out.println("Elige tipo de plaza: 1. Común (" + precioPlazasComunesC1 + "€) | 2. VIP (" + precioPlazasVipC1 + "€)");
                                                int tipoPlaza = s.nextInt();
                                                if (tipoPlaza == 1 && plazasComunesC1 > 0 && saldoSocio2 >= precioPlazasComunesC1) {
                                                    if (nombreClase1Socio2.equals("")) {
                                                        nombreClase1Socio2 = nombreClase1;
                                                        tipoPlaza1Socio2 = "Común";
                                                    } else if (nombreClase2Socio2.equals("")) {
                                                        nombreClase2Socio2 = nombreClase1;
                                                        tipoPlaza2Socio2 = "Común";
                                                    } else if (nombreClase3Socio2.equals("")) {
                                                        nombreClase3Socio2 = nombreClase1;
                                                        tipoPlaza3Socio2 = "Común";
                                                    } else {
                                                        System.out.println("Ya tienes el máximo de 3 clases.");
                                                        break;
                                                    }
                                                    saldoSocio2 -= precioPlazasComunesC1;
                                                    saldoEntrenador += precioPlazasComunesC1 * 0.9f;
                                                    saldoAdmin += precioPlazasComunesC1 * 0.1f;
                                                    plazasComunesC1--;
                                                    inscritosClase1++;
                                                    System.out.println("Inscripción realizada en plaza Común.");
                                                } else if (tipoPlaza == 2 && plazasVipC1 > 0 && saldoSocio2 >= precioPlazasVipC1) {
                                                    if (nombreClase1Socio2.equals("")) {
                                                        nombreClase1Socio2 = nombreClase1;
                                                        tipoPlaza1Socio2 = "VIP";
                                                    } else if (nombreClase2Socio2.equals("")) {
                                                        nombreClase2Socio2 = nombreClase1;
                                                        tipoPlaza2Socio2 = "VIP";
                                                    } else if (nombreClase3Socio2.equals("")) {
                                                        nombreClase3Socio2 = nombreClase1;
                                                        tipoPlaza3Socio2 = "VIP";
                                                    } else {
                                                        System.out.println("Ya tienes el máximo de 3 clases.");
                                                        break;
                                                    }
                                                    saldoSocio2 -= precioPlazasVipC1;
                                                    saldoEntrenador += precioPlazasVipC1 * 0.9f;
                                                    saldoAdmin += precioPlazasVipC1 * 0.1f;
                                                    plazasVipC1--;
                                                    inscritosClase1++;
                                                    System.out.println("Inscripción realizada en plaza VIP.");
                                                } else {
                                                    System.out.println("No hay plazas de ese tipo disponibles o no tienes saldo suficiente.");
                                                }
                                            }
                                        }
                                        case 2 -> {
                                            if (nombreClase2.equals("")) {
                                                System.out.println("Esta clase aún no ha sido creada.");
                                            } else if (nombreClase1Socio2.equals(nombreClase2) || nombreClase2Socio2.equals(nombreClase2) || nombreClase3Socio2.equals(nombreClase2)) {
                                                System.out.println("Ya estás inscrito en esta clase.");
                                            } else if (inscritosClase2 >= aforoClase2) {
                                                System.out.println("La clase está completa.");
                                            } else {
                                                System.out.println("Elige tipo de plaza: 1. Común (" + precioPlazasComunesC2 + "€) | 2. VIP (" + precioPlazasVipC2 + "€)");
                                                int tipoPlaza = s.nextInt();
                                                if (tipoPlaza == 1 && plazasComunesC2 > 0 && saldoSocio2 >= precioPlazasComunesC2) {
                                                    if (nombreClase1Socio2.equals("")) {
                                                        nombreClase1Socio2 = nombreClase2;
                                                        tipoPlaza1Socio2 = "Común";
                                                    } else if (nombreClase2Socio2.equals("")) {
                                                        nombreClase2Socio2 = nombreClase2;
                                                        tipoPlaza2Socio2 = "Común";
                                                    } else if (nombreClase3Socio2.equals("")) {
                                                        nombreClase3Socio2 = nombreClase2;
                                                        tipoPlaza3Socio2 = "Común";
                                                    } else {
                                                        System.out.println("Ya tienes el máximo de 3 clases.");
                                                        break;
                                                    }
                                                    saldoSocio2 -= precioPlazasComunesC2;
                                                    saldoEntrenador += precioPlazasComunesC2 * 0.9f;
                                                    saldoAdmin += precioPlazasComunesC2 * 0.1f;
                                                    plazasComunesC2--;
                                                    inscritosClase2++;
                                                    System.out.println("Inscripción realizada en plaza Común.");
                                                } else if (tipoPlaza == 2 && plazasVipC2 > 0 && saldoSocio2 >= precioPlazasVipC2) {
                                                    if (nombreClase1Socio2.equals("")) {
                                                        nombreClase1Socio2 = nombreClase2;
                                                        tipoPlaza1Socio2 = "VIP";
                                                    } else if (nombreClase2Socio2.equals("")) {
                                                        nombreClase2Socio2 = nombreClase2;
                                                        tipoPlaza2Socio2 = "VIP";
                                                    } else if (nombreClase3Socio2.equals("")) {
                                                        nombreClase3Socio2 = nombreClase2;
                                                        tipoPlaza3Socio2 = "VIP";
                                                    } else {
                                                        System.out.println("Ya tienes el máximo de 3 clases.");
                                                        break;
                                                    }
                                                    saldoSocio2 -= precioPlazasVipC2;
                                                    saldoEntrenador += precioPlazasVipC2 * 0.9f;
                                                    saldoAdmin += precioPlazasVipC2 * 0.1f;
                                                    plazasVipC2--;
                                                    inscritosClase2++;
                                                    System.out.println("Inscripción realizada en plaza VIP.");
                                                } else {
                                                    System.out.println("No hay plazas de ese tipo disponibles o no tienes saldo suficiente.");
                                                }
                                            }
                                        }
                                        case 3 -> {
                                            if (nombreClase3.equals("")) {
                                                System.out.println("Esta clase aún no ha sido creada.");
                                            } else if (nombreClase1Socio2.equals(nombreClase3) || nombreClase2Socio2.equals(nombreClase3) || nombreClase3Socio2.equals(nombreClase3)) {
                                                System.out.println("Ya estás inscrito en esta clase.");
                                            } else if (inscritosClase3 >= aforoClase3) {
                                                System.out.println("La clase está completa.");
                                            } else {
                                                System.out.println("Elige tipo de plaza: 1. Común (" + precioPlazasComunesC3 + "€) | 2. VIP (" + precioPlazasVipC3 + "€)");
                                                int tipoPlaza = s.nextInt();
                                                if (tipoPlaza == 1 && plazasComunesC3 > 0 && saldoSocio2 >= precioPlazasComunesC3) {
                                                    if (nombreClase1Socio2.equals("")) {
                                                        nombreClase1Socio2 = nombreClase3;
                                                        tipoPlaza1Socio2 = "Común";
                                                    } else if (nombreClase2Socio2.equals("")) {
                                                        nombreClase2Socio2 = nombreClase3;
                                                        tipoPlaza2Socio2 = "Común";
                                                    } else if (nombreClase3Socio2.equals("")) {
                                                        nombreClase3Socio2 = nombreClase3;
                                                        tipoPlaza3Socio2 = "Común";
                                                    } else {
                                                        System.out.println("Ya tienes el máximo de 3 clases.");
                                                        break;
                                                    }
                                                    saldoSocio2 -= precioPlazasComunesC3;
                                                    saldoEntrenador += precioPlazasComunesC3 * 0.9f;
                                                    saldoAdmin += precioPlazasComunesC3 * 0.1f;
                                                    plazasComunesC3--;
                                                    inscritosClase3++;
                                                    System.out.println("Inscripción realizada en plaza Común.");
                                                } else if (tipoPlaza == 2 && plazasVipC3 > 0 && saldoSocio2 >= precioPlazasVipC3) {
                                                    if (nombreClase1Socio2.equals("")) {
                                                        nombreClase1Socio2 = nombreClase3;
                                                        tipoPlaza1Socio2 = "VIP";
                                                    } else if (nombreClase2Socio2.equals("")) {
                                                        nombreClase2Socio2 = nombreClase3;
                                                        tipoPlaza2Socio2 = "VIP";
                                                    } else if (nombreClase3Socio2.equals("")) {
                                                        nombreClase3Socio2 = nombreClase3;
                                                        tipoPlaza3Socio2 = "VIP";
                                                    } else {
                                                        System.out.println("Ya tienes el máximo de 3 clases.");
                                                        break;
                                                    }
                                                    saldoSocio2 -= precioPlazasVipC3;
                                                    saldoEntrenador += precioPlazasVipC3 * 0.9f;
                                                    saldoAdmin += precioPlazasVipC3 * 0.1f;
                                                    plazasVipC3--;
                                                    inscritosClase3++;
                                                    System.out.println("Inscripción realizada en plaza VIP.");
                                                } else {
                                                    System.out.println("No hay plazas de ese tipo disponibles o no tienes saldo suficiente.");
                                                }
                                            }
                                        }
                                        case 4 -> {
                                        }
                                        default -> System.out.println("Ese número no está en el menú");
                                    }
                                } while (menuClasesSocio2 != 4);
                            }
                            case 3 -> saldoSocio2 = gestionarCartera(saldoSocio2, s);
                            case 4 -> amigosSocio2 = gestionarAmigos(amigosSocio2, s);
                            case 5 -> {
                                System.out.println("---Configuración---");
                                System.out.println("Introduce tu contraseña actual para continuar: ");
                                String passActual = s.next();
                                if (passActual.equals(passSocio2)) {
                                    System.out.println("Introduce el nuevo nombre de usuario: ");
                                    userSocio2 = s.next();
                                    System.out.println("Introduce la nueva contraseña: ");
                                    passSocio2 = s.next();
                                    System.out.println("Datos actualizados correctamente.");
                                } else {
                                    System.out.println("Contraseña actual incorrecta.");
                                }
                            }
                            case 6 -> System.out.println("Hasta pronto");
                            default -> System.out.println("Ese número no está en el menú.");
                        }

                    } while (menuSocio != 6);
                }

                case 100 -> {
                    int menuEntrenador = 0;
                    do {
                        mostrarMenuPrincipalEntrenador(saldoEntrenador);
                        menuEntrenador = s.nextInt();

                        switch (menuEntrenador) {
                            case 1 -> {
                                int menuClasesEntrenador = 0;
                                do {
                                    System.out.println("---Mis clases---");
                                    System.out.println("Selecciona una clase para modificarla o eliminarla, si el hueco está vacío podras añadir una clase en ese lugar: ");
                                    mostrarClasesDetalladas(
                                            nombreClase1, descripcionClase1, categoriaClase1, fechaClase1, horaClase1, salaClase1, aforoClase1, inscritosClase1, descripcionPlazaComunC1, plazasComunesC1, descripcionPlazaVipC1, plazasVipC1, precioPlazasComunesC1, precioPlazasVipC1,
                                            nombreClase2, descripcionClase2, categoriaClase2, fechaClase2, horaClase2, salaClase2, aforoClase2, inscritosClase2, descripcionPlazaComunC2, plazasComunesC2, descripcionPlazaVipC2, plazasVipC2, precioPlazasComunesC2, precioPlazasVipC2,
                                            nombreClase3, descripcionClase3, categoriaClase3, fechaClase3, horaClase3, salaClase3, aforoClase3, inscritosClase3, descripcionPlazaComunC3, plazasComunesC3, descripcionPlazaVipC3, plazasVipC3, precioPlazasComunesC3, precioPlazasVipC3);
                                    System.out.println("\n4.Salir");
                                    menuClasesEntrenador = s.nextInt();

                                    switch (menuClasesEntrenador) {
                                        case 1 -> {
                                            if (!nombreClase1.equals("") && !creadaPorEntrenadorC1) {
                                                System.out.println("No puedes modificar o eliminar una clase creada por el administrador.");
                                            } else {
                                                int menuClase1Entrenador = 0;
                                                do {
                                                    System.out.println("1. Eliminar");
                                                    System.out.println("2. Añadir o modificar");
                                                    System.out.println("3. Salir");
                                                    menuClase1Entrenador = s.nextInt();
                                                    s.nextLine();

                                                    switch (menuClase1Entrenador) {
                                                        case 1 -> {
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
                                                            creadaPorEntrenadorC1 = false;
                                                        }
                                                        case 2 -> {
                                                            System.out.println("Nombre: ");
                                                            nombreClase1 = s.nextLine();
                                                            System.out.println("Descripción: ");
                                                            descripcionClase1 = s.nextLine();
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
                                                            s.nextLine();
                                                            System.out.println("Descripción plaza común: ");
                                                            descripcionPlazaComunC1 = s.nextLine();
                                                            System.out.println("Plazas comunes: ");
                                                            plazasComunesC1 = s.nextInt();
                                                            System.out.println("Precio plaza comun: ");
                                                            precioPlazasComunesC1 = s.nextFloat();
                                                            s.nextLine();
                                                            System.out.println("Descripción plaza VIP: ");
                                                            descripcionPlazaVipC1 = s.nextLine();
                                                            System.out.println("Plazas VIP: ");
                                                            plazasVipC1 = s.nextInt();
                                                            System.out.println("Precio plaza VIP: ");
                                                            precioPlazasVipC1 = s.nextFloat();
                                                            creadaPorEntrenadorC1 = true;
                                                        }
                                                        case 3 -> System.out.println("");
                                                        default -> System.out.println("Ese número no está en el menú");
                                                    }
                                                } while (menuClase1Entrenador != 3);
                                            }
                                        }
                                        case 2 -> {
                                            if (!nombreClase2.equals("") && !creadaPorEntrenadorC2) {
                                                System.out.println("No puedes modificar o eliminar una clase creada por el administrador.");
                                            } else {
                                                int menuClase2Entrenador = 0;
                                                do {
                                                    System.out.println("1. Eliminar");
                                                    System.out.println("2. Añadir o modificar");
                                                    System.out.println("3. Salir");
                                                    menuClase2Entrenador = s.nextInt();
                                                    s.nextLine();

                                                    switch (menuClase2Entrenador) {
                                                        case 1 -> {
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
                                                            creadaPorEntrenadorC2 = false;
                                                        }
                                                        case 2 -> {
                                                            System.out.println("Nombre: ");
                                                            nombreClase2 = s.nextLine();
                                                            System.out.println("Descripción: ");
                                                            descripcionClase2 = s.nextLine();
                                                            System.out.println("Categoria: ");
                                                            categoriaClase2 = s.nextLine();
                                                            System.out.println("Fecha: ");
                                                            fechaClase2 = s.nextLine();
                                                            System.out.println("Hora: ");
                                                            horaClase2 = s.nextLine();
                                                            System.out.println("Sala: ");
                                                            salaClase2 = s.nextInt();
                                                            System.out.println("Aforo: ");
                                                            aforoClase2 = s.nextInt();
                                                            s.nextLine();
                                                            System.out.println("Descripción plaza común: ");
                                                            descripcionPlazaComunC2 = s.nextLine();
                                                            System.out.println("Plazas comunes: ");
                                                            plazasComunesC2 = s.nextInt();
                                                            System.out.println("Precio plaza comun: ");
                                                            precioPlazasComunesC2 = s.nextFloat();
                                                            s.nextLine();
                                                            System.out.println("Descripción plaza VIP: ");
                                                            descripcionPlazaVipC2 = s.nextLine();
                                                            System.out.println("Plazas VIP: ");
                                                            plazasVipC2 = s.nextInt();
                                                            System.out.println("Precio plaza VIP: ");
                                                            precioPlazasVipC2 = s.nextFloat();
                                                            creadaPorEntrenadorC2 = true;
                                                        }
                                                        case 3 -> System.out.println(" ");
                                                        default -> System.out.println("Ese número no está en el menú");
                                                    }
                                                } while (menuClase2Entrenador != 3);
                                            }
                                        }
                                        case 3 -> {
                                            if (!nombreClase3.equals("") && !creadaPorEntrenadorC3) {
                                                System.out.println("No puedes modificar o eliminar una clase creada por el administrador.");
                                            } else {
                                                int menuClase3Entrenador = 0;
                                                do {
                                                    System.out.println("1. Eliminar");
                                                    System.out.println("2. Añadir o modificar");
                                                    System.out.println("3. Salir");
                                                    menuClase3Entrenador = s.nextInt();
                                                    s.nextLine();

                                                    switch (menuClase3Entrenador) {
                                                        case 1 -> {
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
                                                            creadaPorEntrenadorC3 = false;
                                                        }
                                                        case 2 -> {
                                                            System.out.println("Nombre: ");
                                                            nombreClase3 = s.nextLine();
                                                            System.out.println("Descripción: ");
                                                            descripcionClase3 = s.nextLine();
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
                                                            s.nextLine();
                                                            System.out.println("Descripción plaza común: ");
                                                            descripcionPlazaComunC3 = s.nextLine();
                                                            System.out.println("Plazas comunes: ");
                                                            plazasComunesC3 = s.nextInt();
                                                            System.out.println("Precio plaza comun: ");
                                                            precioPlazasComunesC3 = s.nextFloat();
                                                            s.nextLine();
                                                            System.out.println("Descripción plaza VIP: ");
                                                            descripcionPlazaVipC3 = s.nextLine();
                                                            System.out.println("Plazas VIP: ");
                                                            plazasVipC3 = s.nextInt();
                                                            System.out.println("Precio plaza VIP: ");
                                                            precioPlazasVipC3 = s.nextFloat();
                                                            creadaPorEntrenadorC3 = true;
                                                        }
                                                        case 3 -> System.out.println("");
                                                        default -> System.out.println("Ese número no está en el menú");
                                                    }
                                                } while (menuClase3Entrenador != 3);
                                            }
                                        }
                                        case 4 -> {
                                        }
                                        default -> System.out.println("Ese número no está en el menú");
                                    }
                                } while (menuClasesEntrenador != 4);
                            }
                            case 2 -> saldoEntrenador = gestionarCartera(saldoEntrenador, s);
                            case 3 -> {
                                System.out.println("---Configuración---");
                                System.out.println("Introduce tu contraseña actual para continuar: ");
                                String passActual = s.next();
                                if (passActual.equals(passEntrenador)) {
                                    System.out.println("Introduce el nuevo nombre de usuario: ");
                                    userEntrenador = s.next();
                                    System.out.println("Introduce la nueva contraseña: ");
                                    passEntrenador = s.next();
                                    System.out.println("Datos actualizados correctamente.");
                                } else {
                                    System.out.println("Contraseña actual incorrecta.");
                                }
                            }
                            case 4 -> System.out.println("Hasta pronto");
                            default -> System.out.println("Ese número no está en el menú.");
                        }

                    } while (menuEntrenador != 4);
                }

                case 1000 -> {
                    int menuAdmin = 0;
                    do {
                        mostrarMenuPrincipalAdmin(saldoAdmin);
                        menuAdmin = s.nextInt();

                        switch (menuAdmin) {
                            case 1 -> {
                                int menuUsuariosAdmin = 0;
                                do {
                                    System.out.println("---Gestión de usuarios---");
                                    System.out.println("1. Entrenador (" + userEntrenador + ") - " + (bloqueadoEntrenador ? "BLOQUEADO" : "Activo"));
                                    System.out.println("2. Socio 1 (" + userSocio1 + ") - " + (bloqueadoSocio1 ? "BLOQUEADO" : "Activo"));
                                    System.out.println("3. Socio 2 (" + userSocio2 + ") - " + (bloqueadoSocio2 ? "BLOQUEADO" : "Activo"));
                                    System.out.println("4. Salir");
                                    menuUsuariosAdmin = s.nextInt();

                                    switch (menuUsuariosAdmin) {
                                        case 1 -> {
                                            System.out.println("1. Cambiar usuario y contraseña | 2. Bloquear/Desbloquear");
                                            int op = s.nextInt();
                                            if (op == 1) {
                                                System.out.println("Introduce el nuevo nombre de usuario del Entrenador: ");
                                                userEntrenador = s.next();
                                                System.out.println("Introduce la nueva contraseña del Entrenador: ");
                                                passEntrenador = s.next();
                                            } else if (op == 2) {
                                                bloqueadoEntrenador = !bloqueadoEntrenador;
                                                if (!bloqueadoEntrenador) {
                                                    intentosEntrenador = 3;
                                                }
                                                System.out.println("Estado del Entrenador actualizado.");
                                            }
                                        }
                                        case 2 -> {
                                            System.out.println("1. Cambiar usuario y contraseña | 2. Bloquear/Desbloquear");
                                            int op = s.nextInt();
                                            if (op == 1) {
                                                System.out.println("Introduce el nuevo nombre de usuario del Socio 1: ");
                                                userSocio1 = s.next();
                                                System.out.println("Introduce la nueva contraseña del Socio 1: ");
                                                passSocio1 = s.next();
                                            } else if (op == 2) {
                                                bloqueadoSocio1 = !bloqueadoSocio1;
                                                if (!bloqueadoSocio1) {
                                                    intentosSocio1 = 3;
                                                }
                                                System.out.println("Estado del Socio 1 actualizado.");
                                            }
                                        }
                                        case 3 -> {
                                            System.out.println("1. Cambiar usuario y contraseña | 2. Bloquear/Desbloquear");
                                            int op = s.nextInt();
                                            if (op == 1) {
                                                System.out.println("Introduce el nuevo nombre de usuario del Socio 2: ");
                                                userSocio2 = s.next();
                                                System.out.println("Introduce la nueva contraseña del Socio 2: ");
                                                passSocio2 = s.next();
                                            } else if (op == 2) {
                                                bloqueadoSocio2 = !bloqueadoSocio2;
                                                if (!bloqueadoSocio2) {
                                                    intentosSocio2 = 3;
                                                }
                                                System.out.println("Estado del Socio 2 actualizado.");
                                            }
                                        }
                                        case 4 -> {
                                        }
                                        default -> System.out.println("Ese número no está en el menú");
                                    }
                                } while (menuUsuariosAdmin != 4);
                            }
                            case 2 -> {
                                int menuClasesAdmin = 0;
                                do {
                                    System.out.println("---Gestión de clases---");
                                    System.out.println("Selecciona una clase para modificarla o eliminarla, si el hueco está vacío podras añadir una clase en ese lugar: ");
                                    mostrarClasesDetalladas(
                                            nombreClase1, descripcionClase1, categoriaClase1, fechaClase1, horaClase1, salaClase1, aforoClase1, inscritosClase1, descripcionPlazaComunC1, plazasComunesC1, descripcionPlazaVipC1, plazasVipC1, precioPlazasComunesC1, precioPlazasVipC1,
                                            nombreClase2, descripcionClase2, categoriaClase2, fechaClase2, horaClase2, salaClase2, aforoClase2, inscritosClase2, descripcionPlazaComunC2, plazasComunesC2, descripcionPlazaVipC2, plazasVipC2, precioPlazasComunesC2, precioPlazasVipC2,
                                            nombreClase3, descripcionClase3, categoriaClase3, fechaClase3, horaClase3, salaClase3, aforoClase3, inscritosClase3, descripcionPlazaComunC3, plazasComunesC3, descripcionPlazaVipC3, plazasVipC3, precioPlazasComunesC3, precioPlazasVipC3);
                                    System.out.println("\n4.Salir");
                                    menuClasesAdmin = s.nextInt();

                                    switch (menuClasesAdmin) {
                                        case 1 -> {
                                            int menuClase1Admin = 0;
                                            do {
                                                System.out.println("1. Eliminar");
                                                System.out.println("2. Añadir o modificar");
                                                System.out.println("3. Salir");
                                                menuClase1Admin = s.nextInt();
                                                s.nextLine();

                                                switch (menuClase1Admin) {
                                                    case 1 -> {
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
                                                        creadaPorEntrenadorC1 = false;
                                                    }
                                                    case 2 -> {
                                                        System.out.println("Nombre: ");
                                                        nombreClase1 = s.nextLine();
                                                        System.out.println("Descripción: ");
                                                        descripcionClase1 = s.nextLine();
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
                                                        s.nextLine();
                                                        System.out.println("Descripción plaza común: ");
                                                        descripcionPlazaComunC1 = s.nextLine();
                                                        System.out.println("Plazas comunes: ");
                                                        plazasComunesC1 = s.nextInt();
                                                        System.out.println("Precio plaza comun: ");
                                                        precioPlazasComunesC1 = s.nextFloat();
                                                        s.nextLine();
                                                        System.out.println("Descripción plaza VIP: ");
                                                        descripcionPlazaVipC1 = s.nextLine();
                                                        System.out.println("Plazas VIP: ");
                                                        plazasVipC1 = s.nextInt();
                                                        System.out.println("Precio plaza VIP: ");
                                                        precioPlazasVipC1 = s.nextFloat();
                                                        creadaPorEntrenadorC1 = false;
                                                    }
                                                    case 3 -> System.out.println("");
                                                    default -> System.out.println("Ese número no está en el menú");
                                                }
                                            } while (menuClase1Admin != 3);
                                        }
                                        case 2 -> {
                                            int menuClase2Admin = 0;
                                            do {
                                                System.out.println("1. Eliminar");
                                                System.out.println("2. Añadir o modificar");
                                                System.out.println("3. Salir");
                                                menuClase2Admin = s.nextInt();
                                                s.nextLine();

                                                switch (menuClase2Admin) {
                                                    case 1 -> {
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
                                                        creadaPorEntrenadorC2 = false;
                                                    }
                                                    case 2 -> {
                                                        System.out.println("Nombre: ");
                                                        nombreClase2 = s.nextLine();
                                                        System.out.println("Descripción: ");
                                                        descripcionClase2 = s.nextLine();
                                                        System.out.println("Categoria: ");
                                                        categoriaClase2 = s.nextLine();
                                                        System.out.println("Fecha: ");
                                                        fechaClase2 = s.nextLine();
                                                        System.out.println("Hora: ");
                                                        horaClase2 = s.nextLine();
                                                        System.out.println("Sala: ");
                                                        salaClase2 = s.nextInt();
                                                        System.out.println("Aforo: ");
                                                        aforoClase2 = s.nextInt();
                                                        s.nextLine();
                                                        System.out.println("Descripción plaza común: ");
                                                        descripcionPlazaComunC2 = s.nextLine();
                                                        System.out.println("Plazas comunes: ");
                                                        plazasComunesC2 = s.nextInt();
                                                        System.out.println("Precio plaza comun: ");
                                                        precioPlazasComunesC2 = s.nextFloat();
                                                        s.nextLine();
                                                        System.out.println("Descripción plaza VIP: ");
                                                        descripcionPlazaVipC2 = s.nextLine();
                                                        System.out.println("Plazas VIP: ");
                                                        plazasVipC2 = s.nextInt();
                                                        System.out.println("Precio plaza VIP: ");
                                                        precioPlazasVipC2 = s.nextFloat();
                                                        creadaPorEntrenadorC2 = false;
                                                    }
                                                    case 3 -> System.out.println("");
                                                    default -> System.out.println("Ese número no está en el menú");
                                                }
                                            } while (menuClase2Admin != 3);
                                        }
                                        case 3 -> {
                                            int menuClase3Admin = 0;
                                            do {
                                                System.out.println("1. Eliminar");
                                                System.out.println("2. Añadir o modificar");
                                                System.out.println("3. Salir");
                                                menuClase3Admin = s.nextInt();
                                                s.nextLine();

                                                switch (menuClase3Admin) {
                                                    case 1 -> {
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
                                                        creadaPorEntrenadorC3 = false;
                                                    }
                                                    case 2 -> {
                                                        System.out.println("Nombre: ");
                                                        nombreClase3 = s.nextLine();
                                                        System.out.println("Descripción: ");
                                                        descripcionClase3 = s.nextLine();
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
                                                        s.nextLine();
                                                        System.out.println("Descripción plaza común: ");
                                                        descripcionPlazaComunC3 = s.nextLine();
                                                        System.out.println("Plazas comunes: ");
                                                        plazasComunesC3 = s.nextInt();
                                                        System.out.println("Precio plaza comun: ");
                                                        precioPlazasComunesC3 = s.nextFloat();
                                                        s.nextLine();
                                                        System.out.println("Descripción plaza VIP: ");
                                                        descripcionPlazaVipC3 = s.nextLine();
                                                        System.out.println("Plazas VIP: ");
                                                        plazasVipC3 = s.nextInt();
                                                        System.out.println("Precio plaza VIP: ");
                                                        precioPlazasVipC3 = s.nextFloat();
                                                        creadaPorEntrenadorC3 = false;
                                                    }
                                                    case 3 -> System.out.println("");
                                                    default -> System.out.println("Ese número no está en el menú");
                                                }
                                            } while (menuClase3Admin != 3);
                                        }
                                        case 4 -> {
                                        }
                                        default -> System.out.println("Ese número no está en el menú");
                                    }
                                } while (menuClasesAdmin != 4);
                            }
                            case 3 -> saldoAdmin = gestionarCartera(saldoAdmin, s);
                            case 4 -> {
                                System.out.println("---Configuración---");
                                System.out.println("Introduce tu contraseña actual para continuar: ");
                                String passActual = s.next();
                                if (passActual.equals(passAdmin)) {
                                    System.out.println("Introduce el nuevo nombre de usuario: ");
                                    userAdmin = s.next();
                                    System.out.println("Introduce la nueva contraseña: ");
                                    passAdmin = s.next();
                                    System.out.println("Datos actualizados correctamente.");
                                } else {
                                    System.out.println("Contraseña actual incorrecta.");
                                }
                            }
                            case 5 -> System.out.println("Hasta pronto");
                            default -> System.out.println("Ese número no está en el menú.");
                        }

                    } while (menuAdmin != 5);
                }
            }
            validacion = -1;

        } while (validacion == -1);
    }
}