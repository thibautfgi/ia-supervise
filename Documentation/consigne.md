# PROMPT

**ICI, le projet nommer "ia-supervise" possedera un front en angular 21, "ai-front" et un back en java 21 springboot, "ai-moteur".
La bdd  si BESOIn sera en postgresql pour tout sur pgadmin4. **

Tu devra aussi me generer un fichier md, expliquant comment tu as fait pour generer le code, et les etapes a completer pour le deployer sur render, et comment tu as fait pour integrer l'ia dans le projet.

Le contenue visuel est disponible dans ia-supervise/docuementation/images, tu peux les utiliser pour le projet.

j'utilise git pour versionner le projet.*

le projet doit fonctionner en mobile first, j'ai besoin de commander pour le test en local.


# 🎯 Mission


Développer une webapp moderne et interactive qui met en scène l'agence et ses 3 destinations (Paris 1889, Crétacé, Florence 1504) avec des fonctionnalités alimentées par l'IA.

Pour vous aider, ce document rassemble : conseils pratiques, ressources et critères d'évaluation.

> ⚠️ Vous pouvez utiliser vos propres destinations choisies dans le projet TimeTravel précédent.

---

# Brief de l'agence

TimeTravel Agency a besoin d'une présence web interactive permettant aux clients de :

- découvrir des destinations temporelles via une interface immersive
- interagir avec un agent conversationnel qui guide et conseille
- personnaliser leur voyage selon leurs préférences
- réserver et planifier leur voyage temporel

Avant de commencer, formez une équipe de 4 personnes.

Gérez bien votre temps et décidez si vous réalisez les exercices optionnels (2.3 et 3.2).

---

## PHASE 1 — Architecture & Planning (20 min)

### Exercice 1.1 — Définition des features (10 min)

Consigne : définissez les fonctionnalités clés de la webapp.

Fonctionnalités essentielles :

- Page d'accueil
- Hero section (vidéo ou animation de fond)
- Présentation de l'agence
- CTA vers les destinations
- Galerie des destinations
- Cards interactives pour les 3 époques
- Visuels (issus du premier projet TimeTravel)
- Pages d'informations détaillées par destination
- Agent conversationnel / chatbot IA
- Conseils personnalisés
- FAQ automatisée
- Formulaire de réservation (optionnel)
  - sélection destination + dates
  - validation automatisée

### Exercice 1.2 — Maquette rapide (10 min)


 — Template mental : schéma papier ou digital

Navigation recommandée : Header → Hero → Destinations → Chat → Footer

Mission :

- définir la structure de navigation
- identifier les sections clés
- penser responsive (mobile-first)

---

## PHASE 2 — Génération de code avec Vibe Coding (50 min)

! IMPORTANT ! :

**ICI, le projet nommer "ia-supervise" possedera un front en angular 21, "ai-front" et un back en java 21 springboot, "ai-moteur". 
La bdd  si BESOIn sera en postgresql pour tout sur pgadmin4. **

### Exercice 2.1 — Setup & génération initiale (20 min)

Consigne : créez la base de la webapp avec un outil de « vibe coding ».


Mission :

- générer la structure de base
- tester rendu et navigation
- itérer avec 2–3 prompts pour améliorer le design

### Exercice 2.2 — Intégration des assets (15 min)

Consigne : intégrer les visuels du premier projet TimeTravel Agency.

CETTE A DIRE regarde dans documentation / images tu as des exemples pour les 3 destinations, tu peux si besoin les intégrer dans le projet..


Mission :

- uploader les 3 images « hero » des destinations
- les intégrer dans les cartes de destinations
- ajouter éventuellement des vidéos en background ou en gallery
- optimiser le chargement (lazy loading)

### OPTIONNEL — Exercice 2.3 — Ajout d'animations (15 min)

Consigne (optionnel) : ajouter des animations subtiles pour enrichir l'UI.



Exemple de guidelines :

- fade-in progressif des sections au scroll
- animation d'apparition pour le titre du hero
- hover effects sur les cards
- transitions douces entre pages

Style conseillé : durée 0.6–0.8s, easing naturel. Tester la fluidité et éviter la surcharge d'animations.

---

## PHASE 3 — Intelligence Artificielle & Agents (40 min)

### Exercice 3.1 — Agent conversationnel (40 min)

Consigne : intégrer un chatbot IA pour guider les visiteurs.

Solutions possibles :

API directe : Mistral AI API.

m'explique en details comment integre le bot mistral ai, quel clef utiliser, ou les stockers ect


Prompt / contraintes UI du chatbot :

- widget en bas à droite avec icône flottante
- fenêtre de chat qui s'ouvre au clic
- design cohérent (ex. thème sombre, accents dorés)
- placeholder : « Posez‑moi vos questions sur les voyages temporels… »

Le chatbot doit pouvoir répondre à :

- questions sur les destinations
- informations tarifaires (prix fictifs cohérents)
- conseils pour choisir une époque
- FAQ agence

Personnalité recommandée pour le chatbot :

- rôle : assistant virtuel de TimeTravel Agency (agence de voyage temporel de luxe)
- ton : professionnel, chaleureux, passionné d'histoire, enthousiaste sans familiarité excessive

Connaissances minimales :

- Paris 1889 — Belle Époque, Tour Eiffel, Exposition Universelle
- Crétacé (-65M) — dinosaures, nature préhistorique
- Florence 1504 — Renaissance, art, Michel‑Ange

Mission :

- choisir une solution adaptée au niveau de l'équipe
- configurer la personnalité de l'agent
- intégrer le widget dans la webapp
- tester avec 5–6 questions types

Astuce pour développeurs : utilisez l'API Mistral (mistral-small) pour prototyper un backend de chat simple.

### OPTIONNEL — Exercice 3.2 — Automatisation & personnalisation

Consigne (optionnel) : ajouter une fonctionnalité d'automatisation intelligente.

Idées :

- A — Recommandation personnalisée (quiz 3–4 questions + algorithme simple)
- B — Génération dynamique de descriptions (IA génère des textes selon intérêts)
- C — Auto‑complétion intelligente (formulaires avec suggestions IA)

Exemple de quiz (4 questions) :

1. « Quel type d'expérience recherchez‑vous ? »
   - Culturelle et artistique
   - Aventure et nature
   - Élégance et raffinement

2. « Votre période préférée ? »
   - Histoire moderne (XIXe–XXe siècle)
   - Temps anciens et origines
   - Renaissance et classicisme

3. « Vous préférez : »
   - l'effervescence urbaine
   - la nature sauvage
   - l'art et l'architecture

4. « Votre activité idéale : »
   - visiter des monuments
   - observer la faune
   - explorer des musées

Hesite pas a rajouter des options de chats.

À la fin : afficher la destination recommandée avec une explication personnalisée.


Mission : implémenter une (1) fonctionnalité d'automatisation / personnalisation et la tester.

---

## PHASE 4 — Open Source & Déploiement (10 min)

### Exercice 4.1 — Documentation & code (5 min)

Consigne : documenter le projet en respectant les bonnes pratiques open source.

À inclure (minimum) :

- README.md (ou PDF / DOC) contenant :
  - titre et description du projet
  - technologies utilisées
  - features implémentées
  - outils IA utilisés (transparence)
  - instructions d'installation
  - crédits (APIs, modèles, assets)

Exemple de structure README :

```markdown
# TimeTravel Agency - Webapp Interactive

Webapp pour une agence de voyage temporel fictive, créée avec IA générative.

## 🛠️ Stack Technique
- angular 21
- Java 21 Spring Boot, maven
- Mistral AI API
- Hébergement : Render

## ✨ Features
- Landing page interactive
- Galerie de 3 destinations temporelles
- Chatbot IA conversationnel
- Recommandations personnalisées

## 🤖 IA Utilisées
- Code : Bolt.new (Claude 3.5 Sonnet)
- Chatbot : Mistral Small via API
- Visuels : Midjourney + Runway (Projet 1)

## 📄 Licence
Projet pédagogique - M1/M2 Digital & IA
```

### Exercice 4.2 — Déploiement (5 min)

Consigne : rendre la webapp accessible en ligne.

Plateformes recommandées :

- Render

Pareil j'ai besoin d'une documentation sur comment tu as fait pour deployer le projet sur render, et les etapes a suivre pour le faire.
Avec les clefs ect pour le moteur et front.

Mission :

- déployer la webapp
- tester l'URL publique sur mobile et desktop
- vérifier le fonctionnement des features en production

Astuce : Bolt.new permet un déploiement Vercel automatique.

---

## Livrable

À rendre sur Moodle (fin des 2h) :

- URL de la webapp déployée (lien public fonctionnel)
- repository GitHub (ou export du code)
- README.md avec documentation technique

> Attention : une fois envoyé, la remise ne peut plus être modifiée.
