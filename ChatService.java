package com.chatapp;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ChatService {

    // ── Luu tru tin nhan bang List ───────────────────────────────
    private final List<Message> messages = new ArrayList<>();

    // ============================================================
    //  1. GUI TIN NHAN — tu dong gan timestamp
    // ============================================================
    public void sendMessage(String sender, String content) {
        if (sender.isBlank() || content.isBlank()) {
            System.out.println("  ✘ Ten nguoi gui va noi dung khong duoc de trong!");
            return;
        }
        messages.add(new Message(sender, content));
        System.out.println("  ✔ Da gui tin nhan tu [" + sender + "]");
    }

    // ============================================================
    //  2. XEM LICH SU CHAT
    // ============================================================
    public void showHistory() {
        if (messages.isEmpty()) {
            System.out.println("  (Chua co tin nhan nao)");
            return;
        }
        printSeparator("LICH SU CHAT (" + messages.size() + " tin nhan)");
        messages.forEach(m -> System.out.println("  " + m));
        printLine();
    }

    // ============================================================
    //  3. LOC TIN NHAN THEO NGUOI GUI — Streams
    // ============================================================
    public void filterBySender(String sender) {
        List<Message> result = messages.stream()
                .filter(m -> m.getSender().equalsIgnoreCase(sender))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("  Khong co tin nhan nao tu nguoi gui: [" + sender + "]");
            return;
        }
        printSeparator("TIN NHAN TU [" + sender.toUpperCase() + "] — " + result.size() + " tin");
        result.forEach(m -> System.out.println("  " + m));
        printLine();
    }

    // ============================================================
    //  4. LOC TIN NHAN THEO NGAY — Streams + DateTimeParseException
    // ============================================================
    public void filterByDate(String dateInput) {
        // ── Xu ly ngoai le khi nguoi dung nhap sai dinh dang ngay ──
        LocalDate targetDate;
        try {
            targetDate = LocalDate.parse(dateInput, Message.DATE_FORMATTER);
        } catch (DateTimeParseException e) {
            System.out.println("  ✘ Dinh dang ngay sai! Yeu cau: dd/MM/yyyy");
            System.out.println("    Vi du: 28/05/2025");
            return;
        }

        List<Message> result = messages.stream()
                .filter(m -> m.getTimestamp().toLocalDate().isEqual(targetDate))
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            System.out.println("  Khong co tin nhan nao vao ngay: " + dateInput);
            return;
        }
        printSeparator("TIN NHAN NGAY [" + dateInput + "] — " + result.size() + " tin");
        result.forEach(m -> System.out.println("  " + m));
        printLine();
    }

    // ============================================================
    //  5. THONG KE NHANH
    // ============================================================
    public void showStats() {
        if (messages.isEmpty()) { System.out.println("  (Chua co du lieu)"); return; }

        // Dem tin nhan theo tung nguoi gui
        System.out.println();
        printSeparator("THONG KE NGUOI GUI");
        messages.stream()
                .collect(Collectors.groupingBy(Message::getSender, Collectors.counting()))
                .entrySet()
                .stream()
                .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
                .forEach(e -> System.out.printf("  %-20s : %d tin nhan%n", e.getKey(), e.getValue()));
        printLine();
        System.out.println("  Tong so tin nhan: " + messages.size());
    }

    // ============================================================
    //  Tien ich in
    // ============================================================
    private void printSeparator(String title) {
        String line = "─".repeat(55);
        System.out.println("  ┌" + line + "┐");
        System.out.printf("  │ %-53s │%n", title);
        System.out.println("  ├" + line + "┤");
    }

    private void printLine() {
        System.out.println("  └" + "─".repeat(55) + "┘");
    }
}
