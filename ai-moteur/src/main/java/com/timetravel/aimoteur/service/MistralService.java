package com.timetravel.aimoteur.service;

import com.timetravel.aimoteur.dto.ChatDtos.ChatMessage;
import com.timetravel.aimoteur.model.Destination;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Service d'integration de l'API Mistral AI (modele mistral-small).
 *
 * Securite : la cle API n'est JAMAIS exposee au front. Elle est lue cote serveur
 * depuis la variable d'environnement MISTRAL_API_KEY (cf. application.properties).
 *
 * Robustesse : si la cle est absente ou l'appel echoue, le service bascule sur une
 * reponse "fallback" basee sur le catalogue, afin que la demo reste fonctionnelle.
 */
@Service
public class MistralService {

    private static final Logger log = LoggerFactory.getLogger(MistralService.class);
    private static final String MISTRAL_URL = "https://api.mistral.ai/v1/chat/completions";

    private final String apiKey;
    private final String model;
    private final DestinationCatalog catalog;
    private final RestClient restClient;

    public MistralService(
            @Value("${mistral.api-key:}") String apiKey,
            @Value("${mistral.model:mistral-small-latest}") String model,
            DestinationCatalog catalog) {
        this.apiKey = apiKey;
        this.model = model;
        this.catalog = catalog;
        this.restClient = RestClient.create();
    }

    /**
     * Construit le system prompt : personnalite de l'agent + connaissances issues
     * du catalogue (destinations, prix, points forts). Ainsi les reponses restent
     * coherentes avec le contexte reel de l'agence.
     */
    private String buildSystemPrompt() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tu es l'assistant virtuel de TimeTravel Agency, une agence de voyage ")
          .append("temporel de luxe. Ton role est de guider, conseiller et rassurer les clients.\n")
          .append("Ton ton : professionnel, chaleureux, passionne d'histoire, enthousiaste sans ")
          .append("familiarite excessive. Tu reponds en francais, de maniere concise (3-5 phrases max), ")
          .append("et tu termines souvent par une question ou une invitation a reserver.\n")
          .append("Tu ne reponds qu'aux sujets lies a l'agence, aux 3 destinations, aux tarifs, ")
          .append("aux conseils de choix d'epoque et a la FAQ. Si une question sort du cadre, ")
          .append("ramene poliment vers les voyages temporels.\n\n")
          .append("CATALOGUE DES DESTINATIONS (source de verite, utilise ces infos et ces prix) :\n");

        for (Destination d : catalog.findAll()) {
            sb.append("\n- ").append(d.name()).append(" (").append(d.era()).append(") : ")
              .append(d.tagline()).append(". ")
              .append(d.description())
              .append(" Prix : ").append(d.priceEuro()).append(" euros par personne, ")
              .append("duree ").append(d.durationDays()).append(" jours. ")
              .append("Points forts : ").append(String.join(", ", d.highlights())).append(".");
        }

        sb.append("\n\nFAQ : Tous les voyages incluent l'encadrement par des guides experts, ")
          .append("une combinaison temporelle, une assurance paradoxe et un retour garanti. ")
          .append("Les voyageurs n'alterent jamais la ligne temporelle (protocole d'observation). ")
          .append("Aucune connaissance medicale particuliere requise ; un briefing de securite ")
          .append("est realise avant chaque depart.");
        return sb.toString();
    }

    /**
     * Appelle Mistral avec l'historique de conversation. Retourne le texte de reponse,
     * ou null en cas d'echec/cle absente (le controller declenchera alors le fallback).
     */
    public String chat(List<ChatMessage> history) {
        if (apiKey == null || apiKey.isBlank()) {
            log.warn("MISTRAL_API_KEY absente : utilisation de la reponse fallback.");
            return null;
        }

        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(Map.of("role", "system", "content", buildSystemPrompt()));
        for (ChatMessage m : history) {
            messages.add(Map.of("role", m.role(), "content", m.content()));
        }

        Map<String, Object> body = Map.of(
                "model", model,
                "messages", messages,
                "temperature", 0.6,
                "max_tokens", 400
        );

        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> response = restClient.post()
                    .uri(MISTRAL_URL)
                    .header("Authorization", "Bearer " + apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .body(Map.class);

            if (response == null) {
                return null;
            }
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> choices = (List<Map<String, Object>>) response.get("choices");
            if (choices == null || choices.isEmpty()) {
                return null;
            }
            @SuppressWarnings("unchecked")
            Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
            return message != null ? (String) message.get("content") : null;
        } catch (Exception e) {
            log.error("Echec de l'appel Mistral : {}", e.getMessage());
            return null;
        }
    }

    /**
     * Reponse de secours simple basee sur des mots-cles du catalogue,
     * utilisee quand l'API Mistral n'est pas disponible.
     */
    public String fallbackReply(List<ChatMessage> history) {
        String lastUser = history.stream()
                .filter(m -> "user".equals(m.role()))
                .reduce((a, b) -> b)
                .map(ChatMessage::content)
                .orElse("")
                .toLowerCase();

        for (Destination d : catalog.findAll()) {
            String key = d.name().split(" ")[0].toLowerCase();
            if (lastUser.contains(key) || lastUser.contains(d.id())) {
                return d.name() + " (" + d.era() + ") : " + d.tagline() + ". "
                        + "A partir de " + d.priceEuro() + " euros par personne pour "
                        + d.durationDays() + " jours. Souhaitez-vous que je vous aide a reserver ?";
            }
        }

        if (lastUser.contains("prix") || lastUser.contains("tarif") || lastUser.contains("cout")) {
            StringBuilder sb = new StringBuilder("Voici nos tarifs : ");
            catalog.findAll().forEach(d -> sb.append(d.name()).append(" a ")
                    .append(d.priceEuro()).append(" euros ; "));
            sb.append("Quelle epoque vous tente le plus ?");
            return sb.toString();
        }

        return "Bienvenue chez TimeTravel Agency ! Nous proposons 3 voyages temporels d'exception : "
                + "Paris 1889, le Cretace et Florence 1504. Sur quelle epoque puis-je vous renseigner ?";
    }
}
