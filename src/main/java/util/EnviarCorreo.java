package util;

import java.util.Properties;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class EnviarCorreo {

    // ══════════════════════════════════════════════════════
    // CAMBIA ESTAS DOS LÍNEAS CON TU GMAIL Y CONTRASEÑA DE APP
    private static final String CORREO   = "mariocuevasgarcia500sukito@gmail.com";
    private static final String PASSWORD = "vudj rlxe btoa ssps";
    // ══════════════════════════════════════════════════════

    public static boolean enviarCodigo(String destinatario, String codigo, String nombre) 
    {

        Properties props = new Properties();
        props.put("mail.smtp.host",              "smtp.gmail.com");
        props.put("mail.smtp.port",              "587");
        props.put("mail.smtp.auth",              "true");
        props.put("mail.smtp.starttls.enable",   "true");
        props.put("mail.smtp.connectiontimeout", "5000");
        props.put("mail.smtp.timeout",           "5000");
        props.put("mail.smtp.writetimeout",      "5000");

        Session session = Session.getInstance(props, new jakarta.mail.Authenticator() 
        {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(CORREO, PASSWORD);
            }
        });

        try 
        {
            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(CORREO, "Sistema UTCH"));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
            msg.setSubject("Código de verificación — Sistema UTCH");
            msg.setContent(
                "<div style='font-family:Segoe UI,sans-serif;max-width:480px;margin:auto;"
                + "border:1px solid #e2e8f0;border-radius:12px;overflow:hidden'>"
                + "<div style='background:linear-gradient(135deg,#1e3a5f,#2563eb);"
                + "padding:24px;text-align:center'>"
                + "<h2 style='color:#fff;margin:0'>🎓 Sistema UTCH</h2>"
                + "</div>"
                + "<div style='padding:28px'>"
                + "<p style='color:#334155'>Hola <strong>" + nombre + "</strong>,</p>"
                + "<p style='color:#334155'>Gracias por registrarte en el Sistema UTCH.</p>"
                + "<p style='color:#334155'>Tu código de verificación es:</p>"
                + "<div style='text-align:center;margin:24px 0'>"
                + "<span style='font-size:2.5rem;font-weight:700;letter-spacing:.4em;"
                + "color:#2563eb;background:#dbeafe;padding:14px 32px;border-radius:12px;"
                + "display:inline-block'>"
                + codigo
                + "</span>"
                + "</div>"
                + "<p style='color:#64748b;font-size:.85rem'>"
                + "⏱ Este código es válido por 10 minutos.<br>"
                + "Si no solicitaste este registro, ignora este mensaje.</p>"
                + "</div>"
                + "</div>",
                "text/html; charset=utf-8"
            );
            Transport.send(msg);
            return true;
        } catch (MessagingException e) {
            System.out.println("ERROR SMTP: " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
            return false;
        }
    }

    public static String generarCodigo() {
        int codigo = (int)(Math.random() * 900000) + 100000;
        return String.valueOf(codigo);
    }
}