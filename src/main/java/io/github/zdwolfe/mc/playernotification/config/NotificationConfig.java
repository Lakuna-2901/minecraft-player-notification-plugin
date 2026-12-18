package io.github.zdwolfe.mc.playernotification.config;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class NotificationConfig {
  private final List<Map<String, String>> notifiers;

  public NotificationConfig(final List<Map<String, String>> notifiers) {
    if (notifiers == null) {
      this.notifiers = new ArrayList<>();
    } else {
      this.notifiers = notifiers;
    }
  }

  public List<Map<String, String>> getNotifierConfigs() {
    return notifiers;
  }

  public static NotificationConfig fromFileConfiguration(final Plugin plugin) {
    // Port: save/reload the default config before reading it. Upstream read
    // getConfig() first and added an empty-list default, so on first enable
    // the bundled notifier was never seen ("Found 0 notifiers").
    plugin.saveDefaultConfig();
    plugin.reloadConfig();
    FileConfiguration config = plugin.getConfig();

    final List<Map<String, String >> notifiers = (List<Map<String, String>>) config.getList("notifiers");
    plugin.getLogger().info(String.format("Found %s notifiers in config.yml.", notifiers == null ? 0 : notifiers.size()));
    return new NotificationConfig(notifiers);
  }
}
