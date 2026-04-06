package com.universidad.tienda.decorator;

public class LoggingDecorator extends EnvioDecorator {
    public LoggingDecorator(ServicioEnvio d) { super(d); }
    @Override
    public void ejecutar(String p) {
        System.out.println("[LOG] Inicio de envío a las: " + java.time.LocalDateTime.now());
        super.ejecutar(p);
        System.out.println("[LOG] Envío finalizado con éxito.");
    }
}