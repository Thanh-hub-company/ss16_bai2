package com.chatapp;

public class Main {

    public static void main(String[] args) {

        ChatService service = new ChatService();

        // ── Du lieu mau ──────────────────────────────────────────
        service.sendMessage("Alice",   "Chao buoi sang moi nguoi!");
        service.sendMessage("Bob",     "Chao Alice, hom nay troi dep nhi");
        service.sendMessage("Alice",   "Uh, thoi tiet dep that. Lam viec thoi nao");
        service.sendMessage("Charlie", "Chao ca nha! Hom nay ai truc nhat?");
        service.sendMessage("Bob",     "Minh truc. Co gi can ho tro khong?");
        service.sendMessage("Alice",   "Bob oi, ban co the review PR cua minh khong?");
        service.sendMessage("Bob",     "OK, minh se xem ngay!");
        service.sendMessage("Charlie", "Minh vua push code moi len, moi nguoi kiem tra giup nhe");
        // ─────────────────────────────────────────────────────────

        Menu menu = new Menu(service);
        menu.run();
    }
}
