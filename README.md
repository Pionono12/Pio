# SACD · Registro de incidencias

Aplicación de escritorio para registrar incidencias y consultar los cambios desde varias instancias. El cliente Java Swing consulta cada cinco segundos la API de Flask. El backend guarda las incidencias en Supabase.

[Ver el video demostrativo](https://youtu.be/-HaFAqTtUxM)

## Ejecución local

1. En una base propia de Supabase, ejecuta `SACD.sql` para crear la tabla de incidencias.
2. En `SACD_BACKEND`, copia `.env.example` a `.env` y completa la URL y la clave de tu propio proyecto. Conserva la clave en el backend.
3. Con un entorno virtual de Python activo, ejecuta `python -m pip install -r requirements.txt` y luego `python app.py`. La API local escucha en el puerto 5000.
4. Abre `SACD_FRONTEND` como proyecto Maven en NetBeans con un JDK compatible con la versión 26 indicada en el POM. Ejecuta directamente la clase `com.mycompany.sacd_frontend.ui.VentanaPrincipal`.
5. Para reproducir la demostración, abre dos instancias del cliente, registra una incidencia en una y observa la actualización en la otra.
