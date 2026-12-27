package Codigo;

import utilidades.Cadenas;
import java.util.Scanner;

/**
 * Clase principal de la aplicación de gestión de gimnasio FernanGym.
 * Implementa el sistema de acceso con doble factor (OTP), registro de nuevos
 * socios con verificación por token, control de bloqueos por intentos fallidos,
 * gestión de usuarios (hasta 10) y clases (hasta 20) en arrays estáticos,
 * inscripciones con hasta 3 tipos de plaza y cartera digital.
 *
 * @author Raúl Gómez Vera
 * @author Rubén Jiménez
 * @version 4.0
 */
public class FernanGym1 {

    public static final int MAX_USUARIOS = 10;
    public static final int MAX_CLASES = 20;
    public static final int MAX_PLAZAS = 3;
    public static final int MAX_CLASES_SOCIO = 3;

    // ARRAYS DE USUARIOS
    public static String[] usuarios = new String[MAX_USUARIOS];
    public static String[] passwords = new String[MAX_USUARIOS];
    public static String[] correos = new String[MAX_USUARIOS];
    public static String[] roles = new String[MAX_USUARIOS]; // "Admin", "Entrenador", "Socio"
    public static boolean[] bloqueados = new boolean[MAX_USUARIOS];
    public static int[] intentos = new int[MAX_USUARIOS];
    public static float[] saldos = new float[MAX_USUARIOS];

    // ARRAYS POR SOCIO (AMIGOS E INSCRIPCIONES)
    public static String[] amigosSocios = new String[MAX_USUARIOS];
    public static int[][] clasesSocios = new int[MAX_USUARIOS][MAX_CLASES_SOCIO]; // Índice de la clase (-1 si está vacío)
    public static int[][] plazasSocios = new int[MAX_USUARIOS][MAX_CLASES_SOCIO]; // Índice del tipo de plaza (0..2)

    // ARRAYS DE CLASES (20 CLASES, HASTA 3 TIPOS DE PLAZA CADA UNA)
    public static String[] nombresClases = new String[MAX_CLASES];
    public static String[] categoriasClases = new String[MAX_CLASES];
    public static String[] descripcionesClases = new String[MAX_CLASES];
    public static String[] fechasClases = new String[MAX_CLASES];
    public static String[] horasClases = new String[MAX_CLASES];
    public static int[] salasClases = new int[MAX_CLASES];
    public static int[] aforosClases = new int[MAX_CLASES];
    public static int[] inscritosClases = new int[MAX_CLASES];
    public static boolean[] creadaPorEntrenador = new boolean[MAX_CLASES];

    public static String[][] descPlazas = new String[MAX_CLASES][MAX_PLAZAS];
    public static int[][] cantPlazas = new int[MAX_CLASES][MAX_PLAZAS];
    public static float[][] preciosPlazas = new float[MAX_CLASES][MAX_PLAZAS];

    /**
     * Inicializa los usuarios por defecto (1 de cada tipo) y los arrays de socios.
     */
    public static void inicializarUsuarios() {
        for (int i = 0; i < MAX_USUARIOS; i++) {
            amigosSocios[i] = "";
            for (int j = 0; j < MAX_CLASES_SOCIO; j++) {
                clasesSocios[i][j] = -1;
                plazasSocios[i][j] = -1;
            }
        }

        // Posición 0: Admin
        usuarios[0] = "Admin";
        passwords[0] = "Admin";
        correos[0] = "rubynjl22x@gmail.com";
        roles[0] = "Admin";
        bloqueados[0] = false;
        intentos[0] = 3;
        saldos[0] = 0f;

        // Posición 1: Entrenador
        usuarios[1] = "Entrenador";
        passwords[1] = "Entrenador";
        correos[1] = "rubynjl22x@gmail.com";
        roles[1] = "Entrenador";
        bloqueados[1] = false;
        intentos[1] = 3;
        saldos[1] = 0f;

        // Posición 2: Socio1
        usuarios[2] = "Socio1";
        passwords[2] = "Socio1";
        correos[2] = "raulgomezvera8@gmail.com";
        roles[2] = "Socio";
        bloqueados[2] = false;
        intentos[2] = 3;
        saldos[2] = 100f;
    }

    /**
     * Inicializa las clases vacías y crea 1 clase de prueba a mano en la posición 0.
     */
    public static void inicializarClases() {
        for (int i = 0; i < MAX_CLASES; i++) {
            nombresClases[i] = "";
            categoriasClases[i] = "";
            descripcionesClases[i] = "";
            fechasClases[i] = "";
            horasClases[i] = "";
            for (int p = 0; p < MAX_PLAZAS; p++) {
                descPlazas[i][p] = "";
                cantPlazas[i][p] = 0;
                preciosPlazas[i][p] = 0f;
            }
        }

        // Clase de prueba
        nombresClases[0] = "Spinning Intenso";
        categoriasClases[0] = "Cardio";
        descripcionesClases[0] = "Sesión de ciclismo indoor de alta intensidad con música motivadora.";
        fechasClases[0] = "20/05/2026";
        horasClases[0] = "18:00";
        salasClases[0] = 1;
        aforosClases[0] = 20;
        inscritosClases[0] = 0;
        creadaPorEntrenador[0] = true;

        descPlazas[0][0] = "Común";
        cantPlazas[0][0] = 12;
        preciosPlazas[0][0] = 10f;

        descPlazas[0][1] = "VIP";
        cantPlazas[0][1] = 5;
        preciosPlazas[0][1] = 18f;

        descPlazas[0][2] = "Primera fila";
        cantPlazas[0][2] = 3;
        preciosPlazas[0][2] = 22f;
    }

    /**
     * Genera un código OTP de 4 dígitos, lo envía al correo electrónico del usuario
     * y verifica que el código introducido por consola sea correcto.
     */
    public static boolean verificarDobleFactor(String correoDestino, Scanner s) {
        int otpGenerado = Cadenas.generarOTP();
        String asunto = "Código de verificación - FernanGym";
        String cuerpo = "<h2>Verificación en dos pasos</h2>"
                + "<p>Tu código de acceso temporal (OTP) es: <strong>" + otpGenerado + "</strong></p>";

        System.out.println("\nEnviando código de verificación a " + correoDestino + "...");
        Cadenas.enviarConGMail(correoDestino, asunto, cuerpo);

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
     * Registra un nuevo Socio o Entrenador en el primer hueco libre del array de usuarios,
     * validando la fortaleza de la contraseña y verificando su correo electrónico
     * mediante un token OTP de 4 dígitos.
     */
    public static void registrarUsuario(Scanner s) {
        int hueco = -1;
        for (int i = 0; i < MAX_USUARIOS; i++) {
            if (usuarios[i] == null) {
                hueco = i;
                break;
            }
        }

        if (hueco == -1) {
            System.out.println("\nNo se pueden registrar más usuarios (límite alcanzado).\n");
            return;
        }

        System.out.println("\n--- Registro de nuevo usuario ---");
        int opcionRol = 0;
        do {
            System.out.println("¿Qué tipo de cuenta quieres crear?");
            System.out.println("1. Socio");
            System.out.println("2. Entrenador");
            System.out.print("Elige una opción: ");
            opcionRol = s.nextInt();
            if (opcionRol != 1 && opcionRol != 2) {
                System.out.println("Opción no válida. Introduce 1 o 2.");
            }
        } while (opcionRol != 1 && opcionRol != 2);

        String nuevoRol = (opcionRol == 1) ? "Socio" : "Entrenador";

        System.out.print("Introduce tu correo electrónico: ");
        String nuevoCorreo = s.next();

        if (!nuevoCorreo.contains("@") || !nuevoCorreo.contains(".")) {
            System.out.println("Correo electrónico no válido.\n");
            return;
        }

        System.out.print("Introduce tu nombre de usuario: ");
        String nuevoUser = s.next();

        for (int i = 0; i < MAX_USUARIOS; i++) {
            if (usuarios[i] != null && usuarios[i].equalsIgnoreCase(nuevoUser)) {
                System.out.println("Ese nombre de usuario ya está en uso.\n");
                return;
            }
        }

        String nuevaPass = "";
        String passConfirm = "";
        boolean passValida = false;

        do {
            System.out.print("Introduce tu contraseña (mín. 8 car., mayús, minús, número y símbolo): ");
            nuevaPass = s.next();
            if (!Cadenas.esContrasenaFuerte(nuevaPass)) {
                System.out.println("La contraseña no es suficientemente fuerte. Inténtalo de nuevo.");
                continue;
            }
            System.out.print("Repite tu contraseña: ");
            passConfirm = s.next();
            if (!Cadenas.contrasenasIguales(nuevaPass, passConfirm)) {
                System.out.println("Las contraseñas no coinciden. Inténtalo de nuevo.");
            } else {
                passValida = true;
            }
        } while (!passValida);

        if (verificarDobleFactor(nuevoCorreo, s)) {
            usuarios[hueco] = nuevoUser;
            passwords[hueco] = nuevaPass;
            correos[hueco] = nuevoCorreo;
            roles[hueco] = nuevoRol;
            bloqueados[hueco] = false;
            intentos[hueco] = 3;
            saldos[hueco] = 0f;
            System.out.println("\nRegistro como " + nuevoRol + " completado con éxito. Ya puedes iniciar sesión.\n");
        } else {
            System.out.println("No se ha podido completar el registro.\n");
        }
    }

    /**
     * Valida las credenciales de acceso de los usuarios del sistema, gestiona el contador
     * de intentos fallidos, bloquea cuentas tras 3 errores y ejecuta la verificación OTP.
     */
    public static int validarLogin(String userEntrada, String passEntrada, Scanner s) {
        for (int i = 0; i < MAX_USUARIOS; i++) {
            if (usuarios[i] != null && usuarios[i].equals(userEntrada)) {
                if (bloqueados[i]) {
                    System.out.println("\nUsuario " + usuarios[i] + " bloqueado. Contacte con el administrador.\n");
                    return -2;
                }
                if (passwords[i].equals(passEntrada)) {
                    if (verificarDobleFactor(correos[i], s)) {
                        intentos[i] = 3;
                        System.out.println("\nBienvenido " + roles[i] + " (" + usuarios[i] + ").");
                        return i;
                    }
                    return -1;
                } else {
                    intentos[i]--;
                    if (intentos[i] <= 0) {
                        bloqueados[i] = true;
                        System.out.println("\nHas fallado 3 veces. El usuario " + usuarios[i] + " ha sido bloqueado.\n");
                    } else {
                        System.out.println("\nContraseña incorrecta. Te quedan " + intentos[i] + " intentos.\n");
                    }
                    return -1;
                }
            }
        }
        System.out.println("\nUsuario y/o contraseña incorrectos, inténtelo de nuevo.\n");
        return -1;
    }

    public static void mostrarBarraOcupacion(int inscritos, int aforo) {
        int porcentaje = (aforo > 0) ? (inscritos * 100) / aforo : 0;
        int bloquesLlenos = porcentaje / 10;
        String barra = "[";
        for (int i = 0; i < 10; i++) {
            barra += (i < bloquesLlenos) ? "#" : "-";
        }
        barra += "] " + porcentaje + "% (" + inscritos + "/" + aforo + ")";
        System.out.println("Ocupación: " + barra);
    }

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

    public static void mostrarMisClases(int idxSocio) {
        System.out.println("---Mis clases---");
        System.out.println("Seleccione una clase para cancelar la inscripción (o 4 para salir)");
        for (int j = 0; j < MAX_CLASES_SOCIO; j++) {
            int idxClase = clasesSocios[idxSocio][j];
            int idxPlaza = plazasSocios[idxSocio][j];
            if (idxClase != -1 && !nombresClases[idxClase].equals("")) {
                System.out.println((j + 1) + ". " + nombresClases[idxClase]
                        + " (Plaza " + descPlazas[idxClase][idxPlaza] + ")");
            } else {
                System.out.println((j + 1) + ". (Vacío)");
            }
        }
        System.out.println("4. Salir");
    }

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

    public static String gestionarAmigos(String amigos, Scanner s) {
        int menuAmigo = 0;
        do {
            System.out.println("---Amigos---");
            System.out.println("1. Ver amigos");
            System.out.println("2. Añadir amigo");
            System.out.println("3. Salir");
            menuAmigo = s.nextInt();

            switch (menuAmigo) {
                case 1 -> System.out.println(amigos.equals("") ? "Aún no tienes amigos añadidos." : amigos);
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

    public static void mostrarMenuPrincipalEntrenador(float saldo) {
        System.out.println("Saldo: " + saldo);
        System.out.println("---Menú---");
        System.out.println("1. Mis clases");
        System.out.println("2. Cartera digital");
        System.out.println("3. Configuración");
        System.out.println("4. Cerrar sesión");
    }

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
     * Muestra todas las clases creadas en el array estático con sus tipos de plaza.
     */
    public static void mostrarClasesDetalladas() {
        boolean hayClases = false;
        for (int i = 0; i < MAX_CLASES; i++) {
            if (!nombresClases[i].equals("")) {
                hayClases = true;
                System.out.println("\n" + (i + 1) + ". " + nombresClases[i] + " (" + categoriasClases[i] + ")");
                System.out.println("Descripción: " + descripcionesClases[i]);
                System.out.println("Fecha: " + fechasClases[i] + " | Hora: " + horasClases[i] + " | Sala: " + salasClases[i]);
                mostrarBarraOcupacion(inscritosClases[i], aforosClases[i]);
                for (int p = 0; p < MAX_PLAZAS; p++) {
                    if (!descPlazas[i][p].equals("")) {
                        System.out.println("   - Plaza " + (p + 1) + " (" + descPlazas[i][p] + "): "
                                + cantPlazas[i][p] + " disp. | Precio: " + preciosPlazas[i][p] + "€");
                    }
                }
            }
        }
        if (!hayClases) {
            System.out.println("No hay clases creadas todavía.");
        }
    }

    /**
     * Permite crear o modificar una clase en la posición indicada del array,
     * validando la longitud del título (5-50) y de la descripción (20-500) con Cadenas.java.
     */
    public static void editarClase(int idx, boolean esEntrenador, Scanner s) {
        s.nextLine();

        String titulo;
        do {
            System.out.println("Nombre (entre 5 y 50 caracteres): ");
            titulo = s.nextLine();
            if (!Cadenas.longitudValida(titulo, 5, 50)) {
                System.out.println("Error: el título debe tener entre 5 y 50 caracteres.");
            }
        } while (!Cadenas.longitudValida(titulo, 5, 50));
        nombresClases[idx] = titulo;

        String descripcion;
        do {
            System.out.println("Descripción (entre 20 y 500 caracteres): ");
            descripcion = s.nextLine();
            if (!Cadenas.longitudValida(descripcion, 20, 500)) {
                System.out.println("Error: la descripción debe tener entre 20 y 500 caracteres.");
            }
        } while (!Cadenas.longitudValida(descripcion, 20, 500));
        descripcionesClases[idx] = descripcion;

        System.out.println("Categoría: ");
        categoriasClases[idx] = s.nextLine();
        System.out.println("Fecha: ");
        fechasClases[idx] = s.nextLine();
        System.out.println("Hora: ");
        horasClases[idx] = s.nextLine();
        System.out.println("Sala: ");
        salasClases[idx] = s.nextInt();
        System.out.println("Aforo máximo: ");
        aforosClases[idx] = s.nextInt();

        for (int p = 0; p < MAX_PLAZAS; p++) {
            s.nextLine();
            System.out.println("Nombre/descripción del tipo de plaza " + (p + 1) + " (vacío para omitir): ");
            String desc = s.nextLine();
            descPlazas[idx][p] = desc;
            if (!desc.equals("")) {
                System.out.println("Plazas disponibles para " + desc + ": ");
                cantPlazas[idx][p] = s.nextInt();
                System.out.println("Precio para " + desc + ": ");
                preciosPlazas[idx][p] = s.nextFloat();
            } else {
                cantPlazas[idx][p] = 0;
                preciosPlazas[idx][p] = 0f;
            }
        }
        creadaPorEntrenador[idx] = esEntrenador;
        System.out.println("Clase guardada correctamente.");
    }

    /**
     * Elimina una clase y limpia sus plazas en el array estático.
     */
    public static void eliminarClase(int idx) {
        nombresClases[idx] = "";
        categoriasClases[idx] = "";
        descripcionesClases[idx] = "";
        fechasClases[idx] = "";
        horasClases[idx] = "";
        salasClases[idx] = 0;
        aforosClases[idx] = 0;
        inscritosClases[idx] = 0;
        creadaPorEntrenador[idx] = false;
        for (int p = 0; p < MAX_PLAZAS; p++) {
            descPlazas[idx][p] = "";
            cantPlazas[idx][p] = 0;
            preciosPlazas[idx][p] = 0f;
        }
        System.out.println("Clase eliminada.");
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        inicializarUsuarios();
        inicializarClases();

        int validacion = -1;
        int opcionInicio = -1;
        String userEntrada = "";
        String passEntrada = "";

        do {
            System.out.println("=== FERNANGYM ===");
            System.out.println("1. Iniciar sesión");
            System.out.println("2. Registrarse");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcionInicio = s.nextInt();

            if (opcionInicio == 2) {
                registrarUsuario(s);
                continue;
            } else if (opcionInicio == 0) {
                System.out.println("Saliendo de FernanGym...");
                break;
            } else if (opcionInicio != 1) {
                System.out.println("Opción no válida.\n");
                continue;
            }

            System.out.println("Introduzca su usuario: ");
            userEntrada = s.next();
            System.out.println("Introduzca su contraseña: ");
            passEntrada = s.next();

            validacion = validarLogin(userEntrada, passEntrada, s);

            if (validacion >= 0) {
                if (roles[validacion].equals("Socio")) {
                    int menuSocio = 0;
                    do {
                        mostrarMenuPrincipalSocio(saldos[validacion]);
                        menuSocio = s.nextInt();

                        switch (menuSocio) {
                            case 1 -> {
                                mostrarMisClases(validacion);
                                int cancelar = s.nextInt();

                                if (cancelar >= 1 && cancelar <= MAX_CLASES_SOCIO) {
                                    int pos = cancelar - 1;
                                    int idxClase = clasesSocios[validacion][pos];
                                    int idxPlaza = plazasSocios[validacion][pos];

                                    if (idxClase != -1) {
                                        float precio = preciosPlazas[idxClase][idxPlaza];
                                        inscritosClases[idxClase]--;
                                        cantPlazas[idxClase][idxPlaza]++;
                                        saldos[validacion] += precio;
                                        saldos[1] -= precio * 0.9f;
                                        saldos[0] -= precio * 0.1f;

                                        clasesSocios[validacion][pos] = -1;
                                        plazasSocios[validacion][pos] = -1;
                                        System.out.println("Inscripción cancelada e importe devuelto.");
                                    } else {
                                        System.out.println("Ese hueco está vacío.");
                                    }
                                } else if (cancelar != 4) {
                                    System.out.println("Opción no válida.");
                                }
                            }
                            case 2 -> {
                                int opClase = 0;
                                do {
                                    System.out.println("---Clases---");
                                    mostrarClasesDetalladas();
                                    System.out.println("\nIntroduce el número de clase para inscribirte (0 para salir): ");
                                    opClase = s.nextInt();

                                    if (opClase >= 1 && opClase <= MAX_CLASES) {
                                        int idxClase = opClase - 1;
                                        boolean yaInscrito = false;
                                        int huecoLibre = -1;

                                        for (int j = 0; j < MAX_CLASES_SOCIO; j++) {
                                            if (clasesSocios[validacion][j] == idxClase) {
                                                yaInscrito = true;
                                            }
                                            if (clasesSocios[validacion][j] == -1 && huecoLibre == -1) {
                                                huecoLibre = j;
                                            }
                                        }

                                        if (nombresClases[idxClase].equals("")) {
                                            System.out.println("Esta clase aún no ha sido creada.");
                                        } else if (yaInscrito) {
                                            System.out.println("Ya estás inscrito en esta clase.");
                                        } else if (huecoLibre == -1) {
                                            System.out.println("Ya tienes el máximo de 3 clases.");
                                        } else if (inscritosClases[idxClase] >= aforosClases[idxClase]) {
                                            System.out.println("La clase está completa.");
                                        } else {
                                            System.out.println("Elige tipo de plaza:");
                                            for (int p = 0; p < MAX_PLAZAS; p++) {
                                                if (!descPlazas[idxClase][p].equals("")) {
                                                    System.out.println((p + 1) + ". " + descPlazas[idxClase][p]
                                                            + " (" + preciosPlazas[idxClase][p] + "€) - "
                                                            + cantPlazas[idxClase][p] + " disp.");
                                                }
                                            }
                                            int opPlaza = s.nextInt();
                                            int idxPlaza = opPlaza - 1;

                                            if (idxPlaza >= 0 && idxPlaza < MAX_PLAZAS
                                                    && !descPlazas[idxClase][idxPlaza].equals("")
                                                    && cantPlazas[idxClase][idxPlaza] > 0
                                                    && saldos[validacion] >= preciosPlazas[idxClase][idxPlaza]) {
                                                float precio = preciosPlazas[idxClase][idxPlaza];
                                                clasesSocios[validacion][huecoLibre] = idxClase;
                                                plazasSocios[validacion][huecoLibre] = idxPlaza;
                                                saldos[validacion] -= precio;
                                                saldos[1] += precio * 0.9f;
                                                saldos[0] += precio * 0.1f;
                                                cantPlazas[idxClase][idxPlaza]--;
                                                inscritosClases[idxClase]++;
                                                System.out.println("Inscripción realizada en plaza " + descPlazas[idxClase][idxPlaza] + ".");
                                            } else {
                                                System.out.println("Plaza no válida, sin disponibilidad o saldo insuficiente.");
                                            }
                                        }
                                    } else if (opClase != 0) {
                                        System.out.println("Número no válido.");
                                    }
                                } while (opClase != 0);
                            }
                            case 3 -> saldos[validacion] = gestionarCartera(saldos[validacion], s);
                            case 4 -> amigosSocios[validacion] = gestionarAmigos(amigosSocios[validacion], s);
                            case 5 -> {
                                System.out.println("---Configuración---");
                                System.out.println("Introduce tu contraseña actual para continuar: ");
                                String passActual = s.next();
                                if (passActual.equals(passwords[validacion])) {
                                    System.out.println("Introduce el nuevo nombre de usuario: ");
                                    usuarios[validacion] = s.next();
                                    System.out.println("Introduce la nueva contraseña: ");
                                    passwords[validacion] = s.next();
                                    System.out.println("Datos actualizados correctamente.");
                                } else {
                                    System.out.println("Contraseña actual incorrecta.");
                                }
                            }
                            case 6 -> System.out.println("Hasta pronto");
                            default -> System.out.println("Ese número no está en el menú.");
                        }

                    } while (menuSocio != 6);

                } else if (roles[validacion].equals("Entrenador")) {
                    int menuEntrenador = 0;
                    do {
                        mostrarMenuPrincipalEntrenador(saldos[validacion]);
                        menuEntrenador = s.nextInt();

                        switch (menuEntrenador) {
                            case 1 -> {
                                int opClase = 0;
                                do {
                                    System.out.println("---Mis clases---");
                                    mostrarClasesDetalladas();
                                    System.out.println("\nSelecciona un hueco de clase (1-" + MAX_CLASES + ") para añadir/modificar/eliminar (0 para salir): ");
                                    opClase = s.nextInt();

                                    if (opClase >= 1 && opClase <= MAX_CLASES) {
                                        int idxClase = opClase - 1;
                                        if (!nombresClases[idxClase].equals("") && !creadaPorEntrenador[idxClase]) {
                                            System.out.println("No puedes modificar o eliminar una clase creada por el administrador.");
                                        } else {
                                            System.out.println("1. Eliminar | 2. Añadir o modificar | 3. Cancelar");
                                            int op = s.nextInt();
                                            if (op == 1) {
                                                eliminarClase(idxClase);
                                            } else if (op == 2) {
                                                editarClase(idxClase, true, s);
                                            }
                                        }
                                    }
                                } while (opClase != 0);
                            }
                            case 2 -> saldos[validacion] = gestionarCartera(saldos[validacion], s);
                            case 3 -> {
                                System.out.println("---Configuración---");
                                System.out.println("Introduce tu contraseña actual para continuar: ");
                                String passActual = s.next();
                                if (passActual.equals(passwords[validacion])) {
                                    System.out.println("Introduce el nuevo nombre de usuario: ");
                                    usuarios[validacion] = s.next();
                                    System.out.println("Introduce la nueva contraseña: ");
                                    passwords[validacion] = s.next();
                                    System.out.println("Datos actualizados correctamente.");
                                } else {
                                    System.out.println("Contraseña actual incorrecta.");
                                }
                            }
                            case 4 -> System.out.println("Hasta pronto");
                            default -> System.out.println("Ese número no está en el menú.");
                        }

                    } while (menuEntrenador != 4);

                } else if (roles[validacion].equals("Admin")) {
                    int menuAdmin = 0;
                    do {
                        mostrarMenuPrincipalAdmin(saldos[0]);
                        menuAdmin = s.nextInt();

                        switch (menuAdmin) {
                            case 1 -> {
                                int menuUsuariosAdmin = 0;
                                do {
                                    System.out.println("---Gestión de usuarios---");
                                    for (int i = 0; i < MAX_USUARIOS; i++) {
                                        if (usuarios[i] != null) {
                                            System.out.println((i + 1) + ". " + roles[i] + " (" + usuarios[i] + ") - "
                                                    + (bloqueados[i] ? "BLOQUEADO" : "Activo"));
                                        }
                                    }
                                    System.out.println("0. Salir");
                                    menuUsuariosAdmin = s.nextInt();

                                    if (menuUsuariosAdmin >= 1 && menuUsuariosAdmin <= MAX_USUARIOS) {
                                        int idx = menuUsuariosAdmin - 1;
                                        if (usuarios[idx] != null) {
                                            System.out.println("1. Cambiar usuario y contraseña | 2. Bloquear/Desbloquear");
                                            int op = s.nextInt();
                                            if (op == 1) {
                                                System.out.println("Introduce el nuevo nombre de usuario: ");
                                                usuarios[idx] = s.next();
                                                System.out.println("Introduce la nueva contraseña: ");
                                                passwords[idx] = s.next();
                                                System.out.println("Datos actualizados.");
                                            } else if (op == 2) {
                                                bloqueados[idx] = !bloqueados[idx];
                                                if (!bloqueados[idx]) {
                                                    intentos[idx] = 3;
                                                }
                                                System.out.println("Estado del usuario actualizado.");
                                            }
                                        } else {
                                            System.out.println("Ese hueco está vacío.");
                                        }
                                    }
                                } while (menuUsuariosAdmin != 0);
                            }
                            case 2 -> {
                                int opClase = 0;
                                do {
                                    System.out.println("---Gestión de clases---");
                                    mostrarClasesDetalladas();
                                    System.out.println("\nSelecciona un hueco de clase (1-" + MAX_CLASES + ") para añadir/modificar/eliminar (0 para salir): ");
                                    opClase = s.nextInt();

                                    if (opClase >= 1 && opClase <= MAX_CLASES) {
                                        int idxClase = opClase - 1;
                                        System.out.println("1. Eliminar | 2. Añadir o modificar | 3. Cancelar");
                                        int op = s.nextInt();
                                        if (op == 1) {
                                            eliminarClase(idxClase);
                                        } else if (op == 2) {
                                            editarClase(idxClase, false, s);
                                        }
                                    }
                                } while (opClase != 0);
                            }
                            case 3 -> saldos[0] = gestionarCartera(saldos[0], s);
                            case 4 -> {
                                System.out.println("---Configuración---");
                                System.out.println("Introduce tu contraseña actual para continuar: ");
                                String passActual = s.next();
                                if (passActual.equals(passwords[validacion])) {
                                    System.out.println("Introduce el nuevo nombre de usuario: ");
                                    usuarios[validacion] = s.next();
                                    System.out.println("Introduce la nueva contraseña: ");
                                    passwords[validacion] = s.next();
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

        } while (opcionInicio != 0);
    }
}