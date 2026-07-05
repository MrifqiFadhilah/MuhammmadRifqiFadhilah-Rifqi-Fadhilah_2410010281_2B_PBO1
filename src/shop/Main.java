package shop;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        Produk[] daftarBelanja = new Produk[2];
        
        try {
            for (int i = 0; i < daftarBelanja.length; i++ ) {
                System.out.println("Masukan nama makanan ke=" + (i+1) + ":");
                String nama = input.nextLine();
                
                System.out.println("Masukab Harga: ");
                double harga = input.nextDouble();
                input.nextLine();
                
                daftarBelanja[i] = new Makanan(nama,harga,"2027-12-31");
            }
            System.out.println("== Daftar Makanan Anda ==");
            for (Produk p : daftarBelanja) {
                p.tampilkanInfo();
                if (p.getHarga() > 50000) {
                    System.out.println("Makanan ini agak Mahal dan Mewah!");
                } else {
                    System.out.println("Makanan ini Murah!");
                }
            }
        } catch (Exception e){
            System.out.println("Terjadi kesalahan input! Pastikan masukan angka pada bagian harga!");
        
        }
    }
}
