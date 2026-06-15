import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Laptop selectedLaptop = null;
        
        // Menu pemilihan laptop sesuai soal nomor 2 & 3
        System.out.println("=== PILIH LAPTOP ===");
        System.out.println("1. Toshiba");
        System.out.println("2. MacBook");
        System.out.print("Masukkan pilihan (Angka atau Nama): ");
        
        String pilihan = input.nextLine().trim().toLowerCase(); 

        if (pilihan.equals("1") || pilihan.equals("toshiba")) {
            selectedLaptop = new Toshiba();
        } else if (pilihan.equals("2") || pilihan.equals("macbook")) {
            selectedLaptop = new MacBook();
        } else {
            System.out.println("Pilihan tidak valid. Program dihentikan.");
            input.close();
            return;
        }

        LaptopUser user = new LaptopUser(selectedLaptop);
        String aksi;

        System.out.println("\n=== KONTROL LAPTOP ===");
        System.out.println("Ketik 'ON'   : Menyala");
        System.out.println("Ketik 'OFF'  : Mematikan");
        System.out.println("Ketik 'UP'   : Volume Naik");
        System.out.println("Ketik 'DOWN' : Volume Turun");
        System.out.println("Ketik 'EXIT' : Keluar");
        System.out.println("-----------------------");

        do {
            System.out.print("Masukkan perintah: ");
            aksi = input.nextLine().trim().toUpperCase();

            switch (aksi) {
                case "ON":
                    user.turnOnLaptop();
                    break;
                case "OFF":
                    user.turnOffLaptop();
                    break;
                case "UP":
                    user.makeLaptopLouder();
                    break;
                case "DOWN":
                    user.makeLaptopSilent();
                    break;
                case "EXIT":
                    System.out.println("Keluar dari program kontrol.");
                    break;
                default:
                    System.out.println("Perintah tidak dikenal! (Gunakan: ON, OFF, UP, DOWN, EXIT)");
            }
        } while (!aksi.equals("EXIT"));

        input.close();
    }
}