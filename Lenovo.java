public class Lenovo implements Laptop {
    private int volume;
    private boolean isPowerOn;

    public Lenovo() {
        this.volume = 50; // Volume awal standar
        this.isPowerOn = false;
    }

    @Override
    public void powerOn() {
        isPowerOn = true;
        System.out.println("Laptop menyala... Welcome to Lenovo!");
    }

    @Override
    public void powerOff() {
        isPowerOn = false;
        System.out.println("Laptop dimatikan.");
    }

    @Override
    public void volumeUp() {
        if (isPowerOn) {
            if (this.volume == MAX_VOLUME) {
                System.out.println("Volume sudah maksimal (100%)");
            } else {
                this.volume += 10;
                System.out.println("Volume sekarang: " + this.volume + "%");
            }
        } else {
            System.out.println("Nyalakan laptop terlebih dahulu!");
        }
    }

    @Override
    public void volumeDown() {
        if (isPowerOn) {
            if (this.volume == MIN_VOLUME) {
                System.out.println("Volume sudah 0%");
            } else {
                this.volume -= 10;
                System.out.println("Volume sekarang: " + this.volume + "%");
            }
        } else {
            System.out.println("Nyalakan laptop terlebih dahulu!");
        }
    }
}