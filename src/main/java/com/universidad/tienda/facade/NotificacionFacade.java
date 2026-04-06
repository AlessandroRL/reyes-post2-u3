package com.universidad.tienda.facade;

import org.springframework.stereotype.Component;

@Component
public class NotificacionFacade {
    private final EmailService emailService = new EmailService();
    private final SMSService smsService = new SMSService();
    private final PushService pushService = new PushService();

    /**
     * Este es el método simplificado que usará el resto de la aplicación.
     * La fachada decide qué canales usar según el tipo de alerta.
     */
    public void enviarAlertaPedido(String cliente, String email, String celular, String pedido) {
        String mensaje = "Hola " + cliente + ", tu pedido #" + pedido + " ha sido procesado.";

        emailService.sendEmail(email, "Estado de tu Pedido", mensaje);

        smsService.dispatchSMS(celular, "Pedido #" + pedido + " en camino.");

        pushService.pushNotification("DEV-12345", "Actualización de Pedido", 1);
        
        System.out.println(">>> Fachada: Notificaciones multicanal enviadas exitosamente.");
    }
}