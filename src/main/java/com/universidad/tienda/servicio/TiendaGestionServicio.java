package com.universidad.tienda.servicio;

import com.universidad.tienda.decorator.*;
import com.universidad.tienda.facade.NotificacionFacade;
import org.springframework.stereotype.Service;

@Service
public class TiendaGestionServicio {

    private final NotificacionFacade notificaciones;

    public TiendaGestionServicio(NotificacionFacade notificaciones) {
        this.notificaciones = notificaciones;
    }

    public void procesarOrdenCompleta(String item, String cliente, String email, String cel) {
        ServicioEnvio envio = new LoggingDecorator(new EnvioBasico());
        envio.ejecutar(item);

        notificaciones.enviarAlertaPedido(cliente, email, cel, "ORD-2026-001");
    }
}