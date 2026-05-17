package pl.grzybcio.whitelist;

import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;

public class DiscordListener extends ListenerAdapter {

    private final GrzybcioWhitelist plugin;

    public DiscordListener(GrzybcioWhitelist plugin) {
        this.plugin = plugin;
    }

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        if (event.getAuthor().isBot()) return;

        String configuredChannelId = plugin.getConfig().getString("channel-id");
        if (configuredChannelId == null || !configuredChannelId.equals(event.getChannel().getId())) {
            return;
        }

        String messageContent = event.getMessage().getContentRaw().trim();
        if (messageContent.length() > 16 || !messageContent.matches("[a-zA-Z0-9_]+")) {
            event.getMessage().reply("To nie wygląda na poprawny nick z Minecrafta (a-z, 0-9, _, max 16 znaków).").queue();
            return;
        }

        BukkitTasks.runSync(plugin, () -> {
            OfflinePlayer player = Bukkit.getOfflinePlayer(messageContent);

            if (player.isWhitelisted()) {
                String msg = plugin.getConfig().getString("messages.already-whitelisted", "Gracz {player} jest już na whiteliście.")
                        .replace("{player}", messageContent);
                event.getMessage().reply(msg).queue();
            } else {
                player.setWhitelisted(true);
                String msg = plugin.getConfig().getString("messages.success", "Dodano gracza {player} do whitelisty!")
                        .replace("{player}", messageContent);
                event.getMessage().reply(msg).queue();
                plugin.getLogger().info("Discord whitelisted: " + messageContent);
            }
        });
    }
}
