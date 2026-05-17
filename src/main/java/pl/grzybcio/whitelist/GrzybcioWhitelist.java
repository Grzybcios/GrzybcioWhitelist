package pl.grzybcio.whitelist;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.requests.GatewayIntent;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

import java.time.Duration;

public class GrzybcioWhitelist extends JavaPlugin {

    private static final Duration DISCORD_SHUTDOWN_TIMEOUT = Duration.ofSeconds(5);

    private JDA jda;
    private DiscordListener discordListener;
    private static GrzybcioWhitelist instance;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        connectToDiscord();
    }

    @Override
    public void onDisable() {
        disconnectDiscord();
        instance = null;
    }

    public static GrzybcioWhitelist getInstance() {
        return instance;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("grzybciowhitelist")) {
            if (args.length > 0 && args[0].equalsIgnoreCase("reload")) {
                if (!sender.hasPermission("grzybciowhitelist.reload")) {
                    sender.sendMessage("§cNie masz uprawnien!");
                    return true;
                }
                reloadPlugin();
                sender.sendMessage("§aPlugin GrzybcioWhitelist zostal przeladowany!");
                return true;
            }
        }
        return false;
    }

    private void reloadPlugin() {
        reloadConfig();
        disconnectDiscord();
        connectToDiscord();
    }

    private void disconnectDiscord() {
        if (jda == null) {
            return;
        }

        JDA active = jda;
        DiscordListener listener = discordListener;
        jda = null;
        discordListener = null;

        if (listener != null) {
            active.getEventManager().unregister(listener);
        }

        try {
            active.shutdownNow();
            if (!active.awaitShutdown(DISCORD_SHUTDOWN_TIMEOUT)) {
                getLogger().warning("Polaczenie z Discordem nie zostalo zamkniete w ciagu 5 sekund.");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            getLogger().warning("Przerwano oczekiwanie na zamkniecie polaczenia z Discordem.");
        } catch (Exception e) {
            getLogger().warning("Blad podczas zamykania Discorda: " + e.getMessage());
        }
    }

    private void connectToDiscord() {
        String token = getConfig().getString("discord-token");
        if (token == null || token.equals("YOUR_TOKEN_HERE")) {
            getLogger().severe("Nie podano tokenu Discord! Wyłączanie pluginu.");
            return;
        }

        try {
            discordListener = new DiscordListener(this);
            jda = JDABuilder.createDefault(token)
                    .enableIntents(GatewayIntent.MESSAGE_CONTENT)
                    .addEventListeners(discordListener)
                    .build();
            jda.awaitReady();
            getLogger().info("Połączono z Discordem!");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            disconnectDiscord();
            getLogger().severe("Przerwano łączenie z Discordem.");
        } catch (Exception e) {
            disconnectDiscord();
            getLogger().severe("Błąd podczas łączenia z Discordem: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
