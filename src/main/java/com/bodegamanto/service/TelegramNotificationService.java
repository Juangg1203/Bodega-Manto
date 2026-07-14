package com.bodegamanto.service;

import com.bodegamanto.model.Asesoria;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class TelegramNotificationService {

    private static final Logger log = LoggerFactory.getLogger(TelegramNotificationService.class);

    @Value("${telegram.bot.token}")
    private String botToken;

    @Value("${telegram.chat.id}")
    private String chatId;

    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Envía una notificación al chat de Telegram configurado.
     * Si no hay token/chatId configurados, simplemente no hace nada
     * (para que la app funcione igual sin esta integración configurada).
     */
    public void notificarNuevaAsesoria(Asesoria asesoria) {
        if (botToken == null || botToken.isBlank() || chatId == null || chatId.isBlank()) {
            log.info("Telegram no configurado — se omite la notificación de la asesoría {}", asesoria.getId());
            return;
        }

        String mensaje = String.format(
                "🧱 *Nueva asesoría — La Bodega del Manto*\n\n" +
                "*Cliente:* %s\n" +
                "*Proyecto:* %s\n" +
                "*Detalle:* %s",
                asesoria.getUsuarioNombre(),
                asesoria.getTipoProyecto(),
                asesoria.getDetalle()
        );

        enviarMensaje(mensaje);
    }

    public void notificarCambioEstado(Asesoria asesoria) {
        if (botToken == null || botToken.isBlank() || chatId == null || chatId.isBlank()) {
            return;
        }
        String mensaje = String.format(
                "🔔 *Actualización de asesoría*\n\n*Proyecto:* %s\n*Nuevo estado:* %s",
                asesoria.getTipoProyecto(), asesoria.getEstado()
        );
        enviarMensaje(mensaje, chatId);
    }

    /** Notifica directamente al cliente en su propio chat, si configuró uno. */
    public void notificarClientePorSuChat(Asesoria asesoria, String chatIdCliente) {
        if (botToken == null || botToken.isBlank() || chatIdCliente == null || chatIdCliente.isBlank()) {
            return;
        }
        String mensaje = String.format(
                "🔔 *Tu asesoría cambió de estado*\n\n*Proyecto:* %s\n*Nuevo estado:* %s%s",
                asesoria.getTipoProyecto(), asesoria.getEstado(),
                (asesoria.getRespuestaAdmin() != null && !asesoria.getRespuestaAdmin().isBlank())
                        ? "\n*Respuesta:* " + asesoria.getRespuestaAdmin() : ""
        );
        enviarMensaje(mensaje, chatIdCliente);
    }

    private void enviarMensaje(String texto) {
        enviarMensaje(texto, chatId);
    }

    private void enviarMensaje(String texto, String destinoChatId) {
        try {
            String url = "https://api.telegram.org/bot" + botToken + "/sendMessage";
            Map<String, Object> body = Map.of(
                    "chat_id", destinoChatId,
                    "text", texto,
                    "parse_mode", "Markdown"
            );
            restTemplate.postForObject(url, body, String.class);
        } catch (Exception e) {
            // Nunca debe tumbar el flujo principal de guardar la asesoría por un fallo de red/Telegram
            log.warn("No se pudo enviar la notificación de Telegram: {}", e.getMessage());
        }
    }
}
