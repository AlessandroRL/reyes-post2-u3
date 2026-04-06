package com.universidad.tienda.facade;

class SMSService {
    public void dispatchSMS(String phoneNumber, String text) {
        System.out.println("[SMS] Enviando mensaje al número: " + phoneNumber);
        System.out.println("[SMS] Contenido: " + text);
    }
}