package me.leeyi.dyndns;

import org.jspecify.annotations.NonNull;

import me.leeyi.dyndns.base.DNSUpdater;

public class InvalidConfigException extends Exception {
  public InvalidConfigException(final @NonNull DNSUpdater parent, final String message) {
    super(message);
  }
}
