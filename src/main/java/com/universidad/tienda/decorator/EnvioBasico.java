package com.universidad.tienda.decorator;

import org.springframework.stereotype.Component;

@Component
public class EnvioBasico implements ServicioEnvio {
    public void ejecutar(String paquete) {
        System.out.println("Despachando paquete: " + paquete);
    }
}