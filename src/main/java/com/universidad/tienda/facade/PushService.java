package com.universidad.tienda.facade;

class PushService {
    public void pushNotification(String deviceId, String message, int priority) {
        System.out.println("[Push] Dispositivo: " + deviceId + " | Prioridad: " + priority);
        System.out.println("[Push] Mensaje: " + message);
    }
}