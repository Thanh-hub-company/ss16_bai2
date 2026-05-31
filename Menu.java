package com.chatapp;

import java.util.Scanner;

public class Menu {

    private final ChatService service;
    private final Scanner     sc;

    public Menu(ChatService service) {
        this.service = service;
        this.sc      = new Scanner(System.in);
    }

    // ============================================================
    //  Vong lap chinh
    // ============================================================
    public void run() {
        while (true) {
            printMenu();
            int choice = readInt("Nhap lua chon");
            System.out.println();

            switch (choice) {
                case 1 -> handleSend();
                case 2 -> service.showHistory();
                case 3 -> handleFilterBySender();
                case 4 -> handleFilterByDate();
                case 5 -> service.showStats();
                case 0 -> {
                    System.out.println("  Tam biet! Hen gap lai.");
                    sc.close();
                    return;
                }
                default -> System.out.println("  ✘ Lua chon khong hop le (0-5)!");
            }
        }
    }

    // ============================================================
    //  Xu ly gui tin nhan
    // ============================================================
    private void handleSend() {
        System.out.print("  Ten nguoi gui : ");
        String sender  = sc.nextLine().trim();

        System.out.print("  Noi dung      : ");
        String content = sc.nextLine().trim();

        service.sendMessage(sender, content);
    }

    // ============================================================
    //  Xu ly loc theo nguoi gui
    // ============================================================
    private void handleFilterBySender() {
        System.out.print("  Nhap ten nguoi gui can loc : ");
        String sender = sc.nextLine().trim();
        service.filterBySender(sender);
    }

    // ============================================================
    //  Xu ly loc theo ngay — bắt DateTimeParseException ben trong service
    // ============================================================
    private void handleFilterByDate() {
        System.out.print("  Nhap ngay can loc (dd/MM/yyyy) : ");
        String dateInput = sc.nextLine().trim();
        service.filterByDate(dateInput); // xu ly ngoai le trong ChatService
    }

    // ============================================================
    //  Tien ich nhap lieu
    // ============================================================
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt + " : ");
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  ✘ Vui long nhap so nguyen!");
            }
        }
    }

    // ============================================================
    //  In menu
    // ============================================================
    private void printMenu() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║        UNG DUNG CHAT — MENU CHINH       ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  1. Gui tin nhan                        ║");
        System.out.println("║  2. Xem lich su chat                    ║");
        System.out.println("║  3. Loc tin nhan theo nguoi gui         ║");
        System.out.println("║  4. Loc tin nhan theo ngay              ║");
        System.out.println("║  5. Thong ke nguoi gui                  ║");
        System.out.println("║  0. Thoat                               ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }
}
