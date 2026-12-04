package utilidades;

import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

/**
 * Clase de utilidades que proporciona herramientas para la generación de códigos
 * de seguridad OTP y el envío de correos electrónicos mediante el protocolo SMTP de Gmail.
 *
 * @author Raúl Gómez Vera
 * @author Rubén Jiménez
 * @version 2.0
 */
public class Funciones {

    /**
     * Genera un código numérico aleatorio de 4 dígitos (entre 1000 y 9999)
     * para la verificación de acceso en dos pasos.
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
        String remitente = "rubynjl22@gmail.com";
        String clave = "zjvz paah srvk ufyb";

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
}