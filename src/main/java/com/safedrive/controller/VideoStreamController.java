package com.safedrive.controller;
import com.safedrive.dto.AlertMessage;
import com.safedrive.dto.VideoFrameMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.Random;
import java.util.UUID;

@Controller
@RequiredArgsConstructor
@Slf4j
public class VideoStreamController {

    private final SimpMessagingTemplate messagingTemplate;
    private final Random random = new Random();

    @MessageMapping("/video.frame")
    public void handleVideoFrame(@Payload VideoFrameMessage message) {
        log.info("📹 Frame recebido - Sessão: {}", message.getSessionId());

        // TODO: Processar com IA (adicionar depois)
        // Por enquanto, simular alerta aleatório

        if (random.nextInt(20) == 0) { // 5% chance
            AlertMessage alert = AlertMessage.builder()
                    .id(UUID.randomUUID())
                    .type("DROWSINESS")
                    .severity("HIGH")
                    .message("⚠️ Sonolência detectada!")
                    .timestamp(System.currentTimeMillis())
                    .build();

            // Enviar alerta de volta ao cliente
            messagingTemplate.convertAndSend(
                    "/topic/alerts/" + message.getSessionId(),
                    alert
            );

            log.warn("⚠️ Alerta enviado!");
        }
    }
}

