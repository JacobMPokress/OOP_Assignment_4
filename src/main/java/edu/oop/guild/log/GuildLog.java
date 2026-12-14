package edu.oop.guild.log;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class GuildLog {
    private static final GuildLog INSTANCE = new GuildLog();
    private final List<String> logEntries = new ArrayList<>();

    private GuildLog() {
    }

    public static GuildLog getInstance() {
        return INSTANCE;
    }

    public void record(String entry) {
        Objects.requireNonNull(entry, "entry cannot be null");
        logEntries.add(entry);
    }

    public int size() {
        return logEntries.size();
    }

    public List<String> entries() {
        return Collections.unmodifiableList(logEntries);
    }

    public void clear() {
        logEntries.clear();
    }
}