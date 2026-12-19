package me.leeyi.dyndns.base;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.plugin.java.JavaPlugin;
import org.jspecify.annotations.NonNull;

import me.leeyi.dyndns.InvalidConfigException;

@FunctionalInterface
public interface UpdaterCreator {
  public DNSUpdater create(
    final @NonNull JavaPlugin parent,
    final @NonNull ConfigurationSection config
  ) throws InvalidConfigException;
}
