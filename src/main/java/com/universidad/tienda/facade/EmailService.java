package com.universidad.tienda.facade;

class EmailService {
    public void sendEmail(String to, String subject, String body) {
        System.out.println("[Email] Enviando a: " + to + " | Asunto: " + subject);
        System.out.println("[Email] Cuerpo: " + body);
    }
}