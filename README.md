# La Bodega del Manto — Sistema de gestión

Spring Boot 3.3.4 + MongoDB Atlas + JSP + Bootstrap 5 + Spring Security.

## Requisitos locales
- Java 17
- Maven 3.9+
- Una base de datos MongoDB Atlas (gratis) — https://www.mongodb.com/cloud/atlas

## Configuración

1. Crea un cluster gratuito en MongoDB Atlas.
2. En **Network Access**, agrega `0.0.0.0/0` (permite todas las IPs) — necesario porque Render usa IPs dinámicas en el plan free.
3. Copia tu cadena de conexión (botón "Connect" → "Drivers") y reemplázala en `src/main/resources/application.properties`, o mejor, expórtala como variable de entorno:

```bash
export MONGODB_URI="mongodb+srv://usuario:password@cluster0.mongodb.net/bodegamanto"
```

### Notificaciones de Telegram (opcional)

1. Habla con [@BotFather](https://t.me/BotFather) en Telegram, crea un bot con `/newbot` y copia el token.
2. Escríbele a [@userinfobot](https://t.me/userinfobot) para obtener tu `chat_id`.
3. Exporta las variables:

```bash
export TELEGRAM_BOT_TOKEN="123456:ABC-tu-token"
export TELEGRAM_CHAT_ID="123456789"
```

Si no las configuras, la app funciona igual — simplemente no envía notificaciones.

### Recuperación de contraseña por correo (opcional)

1. Si usas Gmail, activa la verificación en 2 pasos y crea una "contraseña de aplicación" en https://myaccount.google.com/apppasswords
2. Exporta las variables:

```bash
export MAIL_USERNAME="tucorreo@gmail.com"
export MAIL_PASSWORD="la-contraseña-de-aplicación-de-16-caracteres"
export APP_BASE_URL="http://localhost:8080"   # en Render, tu dominio real, ej https://bodega-manto.onrender.com
```

Sin estas variables, el link de recuperación queda solo registrado en los logs (útil para pruebas), pero no se envía correo real.

### Resumen de variables de entorno

| Variable | Obligatoria | Para qué |
|---|---|---|
| `MONGODB_URI` | Sí | Conexión a la base de datos |
| `PORT` | No (Render la inyecta sola) | Puerto del servidor |
| `TELEGRAM_BOT_TOKEN` / `TELEGRAM_CHAT_ID` | No | Notificaciones al chat general del negocio |
| `MAIL_USERNAME` / `MAIL_PASSWORD` | No | Recuperación de contraseña por correo |
| `APP_BASE_URL` | No | Link correcto en el correo de recuperación |

## Correr local

```bash
mvn spring-boot:run
```

Abre `http://localhost:8080`. El usuario admin se crea automáticamente la primera vez:

- **Correo:** admin@bodegamanto.com
- **Contraseña:** Bodega2026*

(Cámbiala en `DataLoader.java` antes de desplegar a producción, o edítala luego desde el panel de Usuarios.)

## Desplegar en Render (plan free, 30 días)

1. Sube este proyecto a un repositorio de GitHub.
2. En Render → **New** → **Web Service** → conecta el repositorio.
3. **Runtime:** Docker (Render detecta el `Dockerfile` automáticamente).
4. En **Environment Variables**, agrega:
   - `MONGODB_URI` → tu cadena de conexión de Atlas
   - `TELEGRAM_BOT_TOKEN` y `TELEGRAM_CHAT_ID` → opcional, para notificaciones
   - Render ya inyecta `PORT` automáticamente, no hace falta configurarla.
5. Deploy. La primera compilación con Docker tarda unos minutos.

### Nota sobre el plan free de Render
El servicio se "duerme" tras 15 minutos sin tráfico y tarda ~30-50 segundos en despertar con la siguiente visita. Es normal en el plan gratuito, no es un error de la app.

## Estructura del proyecto

```
src/main/java/com/bodegamanto/
  config/          → Seguridad y carga de datos iniciales
  model/           → Usuario, Producto, Asesoria
  repository/      → Interfaces MongoRepository
  service/         → Lógica de negocio (calculadora, autenticación)
  controller/       → Controladores que devuelven vistas JSP
  controller/api/   → Endpoint REST de la calculadora

src/main/webapp/WEB-INF/views/   → Vistas JSP
src/main/resources/static/       → CSS, imágenes, logos
```

## Funcionalidades incluidas
- Roles: Administrador, Cliente, Usuario (solo ver)
- Catálogo de productos con edición, eliminación y exportación a Excel
- Calculadora de área con las medidas reales de mantos y tejas
- Asesorías con seguimiento de estado y notificación por Telegram
- Registro de ventas con descuento automático de inventario
- Dashboard con gráfica real de ventas de los últimos 6 meses
- Recuperación de contraseña por correo
- Perfil personal con Telegram propio para recibir avisos individuales

## Pendientes sugeridos
- Paginación en el catálogo si crece mucho el número de productos
- Filtros de búsqueda en productos (por categoría, marca, rango de precio)
- Reportes en PDF (ventas, inventario)
