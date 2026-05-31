package com.chatapp;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Message {

    // ── Formatters ───────────────────────────────────────────────
    public static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static final DateTimeFormatter DATETIME_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    // ── Fields ───────────────────────────────────────────────────
    private final String        sender;
    private final String        content;
    private final LocalDateTime timestamp;

    // ── Constructor ──────────────────────────────────────────────
    public Message(String sender, String content) {
        this.sender    = sender;
        this.content   = content;
        this.timestamp = LocalDateTime.now(); // tu dong gan thoi gian
    }

    // ── Getters ──────────────────────────────────────────────────
    public String        getSender()    { return sender; }
    public String        getContent()   { return content; }
    public LocalDateTime getTimestamp() { return timestamp; }

    // ── toString ─────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format("[%s] %-15s : %s",
                timestamp.format(DATETIME_FORMATTER),
                sender,
                content);
    }
}
