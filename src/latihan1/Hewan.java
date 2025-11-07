package latihan1;

public abstract class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    // Method abstrak: wajib diimplementasikan subclass
    public abstract void bersuara();

    // Method konkrit: bisa langsung digunakan semua subclass
    public void makan() {
        System.out.println(nama + " sedang makan");
    }

    public void tidur() {
        System.out.println(nama + " sedang tidur");
    }
}
