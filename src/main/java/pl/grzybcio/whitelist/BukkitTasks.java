package pl.grzybcio.whitelist;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

import java.util.function.Consumer;

/**
 * Uruchamia zadanie na głównym wątku serwera (Spigot, Paper i Folia).
 */
final class BukkitTasks {

    private BukkitTasks() {
    }

    static void runSync(Plugin plugin, Runnable task) {
        if (runOnGlobalRegionScheduler(plugin, task)) {
            return;
        }
        Bukkit.getScheduler().runTask(plugin, task);
    }

    private static boolean runOnGlobalRegionScheduler(Plugin plugin, Runnable task) {
        try {
            Object scheduler = Bukkit.class.getMethod("getGlobalRegionScheduler").invoke(null);
            Consumer<Object> consumer = ignored -> task.run();
            scheduler.getClass()
                    .getMethod("execute", Plugin.class, Consumer.class)
                    .invoke(scheduler, plugin, consumer);
            return true;
        } catch (ReflectiveOperationException ignored) {
            return false;
        }
    }
}
