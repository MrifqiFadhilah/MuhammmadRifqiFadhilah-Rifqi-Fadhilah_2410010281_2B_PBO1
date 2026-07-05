package shop;

public class Produk {
    private String nama;
    private double harga;
    
    public Produk(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }
    
    public void setnama(String nama){
        this.nama = nama;
    }
    
    public void setHarga(double harga){
        this.harga = harga;
    }
    
    public String getNama(){
        return nama;
    }
    public double getHarga(){
        return harga;
    }
    public void tampilkanInfo(){
        System.out.println("Produk: " + nama + " Harga Rp" + harga);
    }
}
