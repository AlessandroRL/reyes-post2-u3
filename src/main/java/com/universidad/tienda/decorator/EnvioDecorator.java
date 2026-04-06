package com.universidad.tienda.decorator;

public abstract class EnvioDecorator implements ServicioEnvio {
    protected final ServicioEnvio decorado;
    public EnvioDecorator(ServicioEnvio decorado) { this.decorado = decorado; }
    public void ejecutar(String paquete) { decorado.ejecutar(paquete); }
}