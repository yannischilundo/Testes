package com.safedrive.dto;
import lombok.Data;
import java.util.UUID;

@Data
public class VideoFrameMessage {
    private UUID sessionId;
    private String frame; // Base64
    private Long timestamp;
}

