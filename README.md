# Taller Unidad 3: Patrones Estructurales II (Decorator & Facade)
**Estudiante:** Alessandro Reyes Lozano
**Institución:** Universidad Francisco de Paula Santander  
**Programa:** Ingeniería de Sistemas  
**Año:** 2026

---

## 1. Análisis de Patrones Implementados

### A. Patrón Decorator
* **Propósito:** Añadir capas de comportamiento (Logging) al servicio de envío sin modificar su estructura original ni recurrir a la herencia masiva.
* **Justificación:** Se utilizó para envolver el `EnvioBasico`. Esto permite que en el futuro podamos añadir más capas (como `ValidacionDecorator` o `SeguroDecorator`) de forma dinámica.
* **Diferencia con Herencia:** En lugar de tener una clase `EnvioConLog`, usamos composición, lo que nos permite combinar decoradores en cualquier orden.

### B. Patrón Facade
* **Propósito:** Proporcionar una interfaz única y simplificada para un subsistema complejo de notificaciones (Email, SMS, Push).
* **Justificación:** El `TiendaGestionServicio` no necesita conocer cómo se conecta cada SDK de terceros. La `NotificacionFacade` encapsula esa complejidad, ofreciendo un solo método `enviarAlertaPedido`.
* **Ventaja:** Si el día de mañana cambiamos el proveedor de SMS, solo modificamos la Fachada, no el código de negocio de la tienda.

---

## 2. Instrucciones de Ejecución

1. **Compilar y Probar:**
   ```bash
   mvn clean test
   ```

![Resultado de la práctica](assets/resultado_u3.png)