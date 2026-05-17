# GrzybcioWhitelist

<p align="center">
  <img src="GrzybcioWhitelist-icon.png" alt="GrzybcioWhitelist" width="128">
</p>

<p align="center">
  <strong>PL:</strong> Automatyczna whitelista serwera Minecraft przez Discord<br>
  <strong>EN:</strong> Automatic Minecraft server whitelist via Discord
</p>

<p align="center">
  <a href="https://www.youtube.com/watch?v=upBEU2wF9uE">▶ Prezentacja / Demo na YouTube</a>
</p>

<p align="center">
  <a href="https://github.com/Grzybcios/GrzybcioWhitelist"><img src="https://img.shields.io/github/stars/Grzybcios/GrzybcioWhitelist?style=social" alt="GitHub stars"></a>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Minecraft-1.21–26.1.2-green" alt="Minecraft versions">
  <img src="https://img.shields.io/badge/Paper%20%7C%20Spigot-supported-blue" alt="Paper or Spigot">
  <img src="https://img.shields.io/badge/Java-21+-orange" alt="Java 21+">
</p>

---

## English

**GrzybcioWhitelist** is a lightweight Paper/Spigot plugin that connects your Minecraft server to Discord. Players can whitelist themselves by sending their username in a designated channel — no need to wait for staff.

### Demo

Watch the plugin in action: **[GrzybcioWhitelist Demo on YouTube](https://www.youtube.com/watch?v=upBEU2wF9uE)**

### Features

- Add players to the server whitelist via a Discord message
- Username validation (`a`–`z`, `A`–`Z`, `0`–`9`, `_`, max. 16 characters)
- Discord bot replies (success, already whitelisted, error)
- Fully customizable messages in `config.yml`
- `/grzybciowhitelist reload` — reload config and reconnect the bot
- Safe Discord disconnect on plugin disable

### Requirements

| Requirement | Details |
|-------------|---------|
| Server software | **Paper** or **Spigot** |
| Minecraft | **1.21.x – 26.1.2** |
| Java | **21+** |
| Discord | Bot with **Message Content** intent enabled |
| Server | Whitelist enabled (`white-list=true` in `server.properties`) |

### Installation

1. Download `GrzybcioWhitelist-1.0-SNAPSHOT.jar` from [Releases](https://github.com/Grzybcios/GrzybcioWhitelist/releases) (or build it yourself).
2. Place the JAR in your server's `plugins/` folder.
3. Start the server once to generate `plugins/GrzybcioWhitelist/config.yml`.
4. Configure the plugin (see below) and run `/grzybciowhitelist reload`.

### Configuration

1. Create a bot in the [Discord Developer Portal](https://discord.com/developers/applications).
2. Enable **Message Content Intent** under the **Bot** tab.
3. Invite the bot to your Discord server.
4. Edit `plugins/GrzybcioWhitelist/config.yml`:

```yaml
discord-token: "YOUR_BOT_TOKEN"
channel-id: "YOUR_CHANNEL_ID"

messages:
  success: "Dodano gracza {player} do whitelisty!"
  already-whitelisted: "Gracz {player} jest już na whiteliście."
  error: "Wystąpił błąd podczas dodawania gracza {player}."
```

5. Reload: `/grzybciowhitelist reload`

### How it works

A player sends their **Minecraft username** on the configured Discord channel (e.g. `Steve`). The bot adds them to the server whitelist and replies in the Discord channel.

### Commands & permissions

| Command | Description | Permission |
|---------|-------------|------------|
| `/grzybciowhitelist reload` | Reloads config and Discord connection | `grzybciowhitelist.reload` (default: OP) |

### Message placeholders

| Placeholder | Description |
|-------------|-------------|
| `{player}` | Player username |

### Build from source

Requirements: **JDK 21+**, **Maven 3.9+**

```bash
git clone https://github.com/Grzybcios/GrzybcioWhitelist.git
cd GrzybcioWhitelist
mvn clean package
```

The compiled JAR will be in `target/GrzybcioWhitelist-1.0-SNAPSHOT.jar`.

> On Windows, if Maven uses an older JDK, set `JAVA_HOME` to JDK 21+ before building.

---

## Polski

**GrzybcioWhitelist** to lekki plugin Paper/Spigot, który łączy serwer Minecraft z Discordem. Gracze mogą dodać się na whitelistę, wysyłając nick na wyznaczonym kanale — bez czekania na administratora.

### Prezentacja

Zobacz działanie pluginu: **[Prezentacja GrzybcioWhitelist na YouTube](https://www.youtube.com/watch?v=upBEU2wF9uE)**

### Funkcje

- Dodawanie graczy na whitelistę przez wiadomość na Discordzie
- Walidacja nicku (`a`–`z`, `A`–`Z`, `0`–`9`, `_`, max. 16 znaków)
- Odpowiedzi bota na Discordzie (sukces, już na whiteliście, błąd)
- Konfigurowalne wiadomości w `config.yml`
- `/grzybciowhitelist reload` — przeładowanie configu i połączenia z botem
- Bezpieczne zamykanie połączenia z Discordem przy wyłączaniu pluginu

### Wymagania

| Wymaganie | Szczegóły |
|-----------|-----------|
| Oprogramowanie | **Paper** lub **Spigot** |
| Minecraft | **1.21.x – 26.1.2** |
| Java | **21+** |
| Discord | Bot z intentem **Message Content** |
| Serwer | Włączona whitelista (`white-list=true` w `server.properties`) |

### Instalacja

1. Pobierz `GrzybcioWhitelist-1.0-SNAPSHOT.jar` z [Releases](https://github.com/Grzybcios/GrzybcioWhitelist/releases) (lub zbuduj samodzielnie).
2. Wrzuć JAR do folderu `plugins/` na serwerze.
3. Uruchom serwer raz, aby wygenerować `plugins/GrzybcioWhitelist/config.yml`.
4. Uzupełnij konfigurację (poniżej) i wykonaj `/grzybciowhitelist reload`.

### Konfiguracja

1. Utwórz bota w [Discord Developer Portal](https://discord.com/developers/applications).
2. Włącz **Message Content Intent** w zakładce **Bot**.
3. Zaproś bota na serwer Discord.
4. Edytuj `plugins/GrzybcioWhitelist/config.yml` (jak w sekcji angielskiej powyżej).
5. Przeładuj: `/grzybciowhitelist reload`

### Jak to działa?

Gracz wysyła na skonfigurowanym kanale Discord **sam nick Minecraft** (np. `Steve`). Bot dodaje go na whitelistę serwera i odpowiada na czacie Discord.

### Komendy i uprawnienia

| Komenda | Opis | Uprawnienie |
|---------|------|-------------|
| `/grzybciowhitelist reload` | Przeładowuje config i połączenie z Discordem | `grzybciowhitelist.reload` (domyślnie: OP) |

### Placeholdery w wiadomościach

| Placeholder | Opis |
|-------------|------|
| `{player}` | Nick gracza |

### Budowanie ze źródeł

Wymagania: **JDK 21+**, **Maven 3.9+**

```bash
git clone https://github.com/Grzybcios/GrzybcioWhitelist.git
cd GrzybcioWhitelist
mvn clean package
```

Gotowy plik: `target/GrzybcioWhitelist-1.0-SNAPSHOT.jar`

> Na Windowsie ustaw `JAVA_HOME` na JDK 21+, jeśli Maven używa starszej Javy.

---

## Links / Linki

| | |
|---|---|
| **GitHub** | https://github.com/Grzybcios/GrzybcioWhitelist |
| **Autor** | https://github.com/Grzybcios |
| **Demo** | https://www.youtube.com/watch?v=upBEU2wF9uE |
| **Modrinth** | *(dodaj link po publikacji)* |

## Author / Autor

**[Grzybcio](https://github.com/Grzybcios)** · [grzybcio.pl](https://grzybcio.pl)

## License / Licencja

All rights reserved. *(Zmień tę sekcję, jeśli dodasz plik LICENSE, np. MIT.)*
