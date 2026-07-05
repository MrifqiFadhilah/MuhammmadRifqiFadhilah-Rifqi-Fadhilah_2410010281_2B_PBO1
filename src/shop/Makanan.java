package shop;

public class Makanan extends Produk {
    private String kadaluarsa;
    
    public Makanan(String nama, double harga, String kadaluarsa) {
        super (nama, harga);
        this.kadaluarsa = kadaluarsa;
    }
    
    @Override
    public void tampilkanInfo() {
        System.out.println("Makanan: " + getNama() + " Harga Rp" + getHarga() + "| Exp: " + kadaluarsa);
    }
}
