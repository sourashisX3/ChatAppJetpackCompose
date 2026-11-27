# EVO Monorepo

A retro-styled chat application monorepo containing an Android (Jetpack Compose)
frontend and a Spring Boot backend.

## Layout

```
.
├── app/                  # Android application (Jetpack Compose)
├── backend/              # Spring Boot backend (Java 21, Maven)
├── compose.yaml          # MySQL 8.4 database for local development
├── gradlew               # Android Gradle wrapper
├── settings.gradle.kts
└── README.md
```

## Design system

The Android UI follows a Deckron-inspired retro pixel / arcade game design
system located in `app/src/main/java/com/android/chatapp/core/designsystem/`:

- `RetroTheme` — warm cream paper (`#F8F0DA`), thick ink outlines (`#171717`),
  flat arcade colors, hard offset shadows, pixel typography.
- `RetroButton`, `RetroCard`, `RetroTextField`, `RetroAvatar`, `RetroChatBubble`,
  `RetroTabs`, `RetroBottomBar`, `RetroScreen`, and more.
- Screens were redesigned: Onboarding, Sign In / Sign Up (OTP), Home, Chat,
  Profile, New Chat.

## Backend

Spring Boot 4.2 / Java 21. Passwordless OTP (email/phone) + JWT access tokens
with rotating refresh tokens. MySQL 8.4 + Flyway.

Run the database:

```bash
docker compose up -d
```

Run the backend:

```bash
cd backend
./mvnw spring-boot:run
```

Backend config lives in `backend/src/main/resources/application.yml`. Local
secrets belong in `backend/.env` (gitignored — never commit it).

## Android

```bash
./gradlew :app:compileDebugKotlin
```

Open `app/` in Android Studio.
