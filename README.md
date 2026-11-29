# DS.2E2--Ejercicio-2-Registro-Centralizado-de-Actividades

#### **Explicación y Razonamiento de la Solución (para documentar):**

&gt; **Razonamiento:** Para consolidar en una única traza cronológica los eventos de préstamos, devoluciones y atención a socios, se implementó la clase `RegistroActividades` bajo el patrón **Singleton**.

* **Centralización de Eventos:** Provee un único punto de registro compartido por todos los sectores de la biblioteca.
* **Constructor Privado y Acceso Estático:** Garantiza que no existan múltiples listas de historial fragmentadas en la aplicación.
* **Encapsulamiento e Inmutabilidad de Consultas:** La colección interna `historial` permanece protegida. Las funciones de consulta (`historialCompleto`, `porSector`, `cantidad`) devuelven listas inmutables (`List.copyOf`) o streams filtrados, impidiendo alteraciones externas del historial.

* <img width="1280" height="358" alt="captura" src="https://github.com/user-attachments/assets/f70fdafb-c546-4604-9582-a58f13f340eb" />
