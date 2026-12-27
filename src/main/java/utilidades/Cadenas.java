package utilidades;

import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

/**
 * Clase de utilidades que proporciona herramientas para la generación de códigos
 * de seguridad OTP, envío de correos electrónicos mediante SMTP de Gmail y
 * validación de cadenas (contraseñas y longitudes de texto).
 *
 * @author Raúl Gómez Vera
 * @author Rubén Jiménez
 * @version 4.0
 */
public class Cadenas {

    /**
     * Genera un código numérico aleatorio de 4 dígitos (entre 1000 y 9999)
     * para la verificación de acceso en dos pasos o registro.
     *
     * @author Rubén Jiménez
     * @return Número entero aleatorio de 4 cifras.
     */
    public static int generarOTP() {
        return (int) (Math.random() * 9000) + 1000;
    }

    /**
     * Envía un correo electrónico en formato HTML utilizando una cuenta de Gmail
     * a través del servidor SMTP seguro de Google.
     *
     * @author Raúl Gómez Vera
     * @param destinatario Dirección de correo electrónico del receptor.
     * @param asunto       Título o asunto del correo electrónico.
     * @param cuerpo       Contenido del mensaje en formato HTML.
     */
    public static void enviarConGMail(String destinatario, String asunto, String cuerpo) {
        String remitente = "rubynjl22x@gmail.com";
        String clave = "zjvzpaahsrvkufyb";

        Properties props = System.getProperties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.user", remitente);
        props.put("mail.smtp.clave", clave);
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.port", "587");

        Session session = Session.getDefaultInstance(props);
        try {
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(remitente));
            message.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse(destinatario));
            message.setSubject(asunto);
            message.setContent(cuerpo, "text/html; charset=utf-8");

            Transport transport = session.getTransport("smtp");
            transport.connect("smtp.gmail.com", remitente, clave);
            transport.sendMessage(message, message.getAllRecipients());
            transport.close();
        } catch (Exception me) {
            me.printStackTrace();
        }
    }

    /**
     * Comprueba si dos contraseñas introducidas son exactamente iguales.
     *
     * @param pass1 Primera contraseña.
     * @param pass2 Segunda contraseña (confirmación).
     * @return true si coinciden; false en caso contrario.
     */
    public static boolean contrasenasIguales(String pass1, String pass2) {
        if (pass1 == null || pass2 == null) {
            return false;
        }
        return pass1.equals(pass2);
    }

    /**
     * Comprueba si una contraseña cumple los requisitos mínimos de fortaleza:
     * al menos 8 caracteres, una minúscula, una mayúscula, un número y un símbolo.
     *
     * @param pass Contraseña a evaluar.
     * @return true si es fuerte; false en caso contrario.
     */
    public static boolean esContrasenaFuerte(String pass) {
        if (pass == null || pass.length() < 8) {
            return false;
        }
        boolean tieneMayus = false;
        boolean tieneMinus = false;
        boolean tieneNum = false;
        boolean tieneSimbolo = false;
        String simbolos = "-_.,*+@$!#%&/()=?¿¡";

        for (int i = 0; i < pass.length(); i++) {
            char c = pass.charAt(i);
            if (Character.isUpperCase(c)) {
                tieneMayus = true;
            } else if (Character.isLowerCase(c)) {
                tieneMinus = true;
            } else if (Character.isDigit(c)) {
                tieneNum = true;
            } else if (simbolos.indexOf(c) != -1) {
                tieneSimbolo = true;
            }
        }
        return tieneMayus && tieneMinus && tieneNum && tieneSimbolo;
    }

    /**
     * Comprueba que la longitud de un texto esté comprendida entre un mínimo
     * y un máximo (ambos incluidos).
     *
     * @param texto Cadena de texto a comprobar.
     * @param min   Longitud mínima permitida.
     * @param max   Longitud máxima permitida.
     * @return true si la longitud es válida; false en caso contrario.
     */
    public static boolean longitudValida(String texto, int min, int max) {
        if (texto == null) {
            return false;
        }
        int longitud = texto.trim().length();
        return longitud >= min && longitud <= max;
    }
}