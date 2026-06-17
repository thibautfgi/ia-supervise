package com.timetravel.aimoteur.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

/**
 * DTOs du chatbot. Le front envoie l'historique de conversation, le moteur
 * y prepend le system prompt (personnalite + connaissances) avant d'appeler Mistral.
 */
public final class ChatDtos {

    private ChatDtos() {
    }

    /** Un message de la conversation. role = "user" | "assistant". */
    public record ChatMessage(
            @NotBlank String role,
            @NotNull String content
    ) {
    }

    /** Requete entrante du widget de chat. */
    public record ChatRequest(
            @NotNull List<ChatMessage> messages
    ) {
    }

    /** Reponse renvoyee au widget. fallback=true quand la cle Mistral est absente/en erreur. */
    public record ChatResponse(
            String reply,
            boolean fallback
    ) {
    }
}
