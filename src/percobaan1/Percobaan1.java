 package percobaan1;
import javax.swing.JOptionPane;
public class Percobaan1 {
    public static void main(String[] args) {
        // TODO code application logic here
        //mendeklarasikan variabel
        int data [][] = {{4, 6, 4, 2, 8, 4, 2, 10}, {4, 6, 4, 2, 8, 4, 2, 10}};
        int jumlah = 0;
        int elemen = 0;
        
        System.out.println("=== DATA ARRAY ===");
        for (int a = 0; a < data.length; a++){
            for (int b = 0; b < data[0].length; b++){
                System.out.print(data[a][b] + " ");
                jumlah += data[a][b];
                elemen++;
            }
            System.out.println(); 
        }
        //jumlah elemen indeks ganjil
        int ganjill = 0; 
        for (int a = 0; a < data.length; a++){
            for (int b = 0; b < data[0].length; b++){
                if (b % 2 == 1){
                    ganjill += data [a][b];
                }
            }
        }
        System.out.println("Jumlah elemen indeks kolom ganjil : " + ganjill);
        //mencari jumlah, elemen, dan rata-rata
        double rata;
        rata = (double) jumlah / elemen;
        System.out.println("Jumlah semua elemen : " + jumlah);
        System.out.println("Total elemen : " + elemen);
        System.out.println("Rata-rata : " + rata);
        
        //untuk menentukan nilai yang dicari
        int cari = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Nilai Yang Dicari : "));
        
        //mengecek kebenaran
        boolean ketemu = false;
        String posisi = ""; 
        //tampilkan semua indeks
        for (int a = 0; a < data.length; a++){
            for (int b = 0; b < data[0].length; b++){
                if (data[a][b] == cari){
                    ketemu = true;
                    posisi += " [" + a + ", " + b + "] ";  
                }
            }
        }
        if (ketemu) {
            JOptionPane.showMessageDialog(null, "Nilai ditemukan di Indeks : " + posisi);
            int baru = Integer.parseInt(JOptionPane.showInputDialog("Masukkan nilai baru : "));
            
            //ganti semua nilai yang sama
            for (int a = 0; a < data.length; a++){
                for (int b = 0; b < data[0].length; b++){
                    if (data[a][b] == cari) {
                        data[a][b] = baru;
                    }
                }
            }
        }else{
            JOptionPane.showMessageDialog(null, "Nilai tidak ditemukan : ");
        }
        System.out.println("\n=== ARRAY SETELAH PERUBAHAN ===");
        for (int a = 0; a < data.length; a++){
            for (int b = 0; b < data[0].length; b++){
                System.out.print(data [a][b] + " ");
            }
            System.out.println();
        }
        //menghitung ulang rata-rata
        int jumlahbaru = 0;
        int elemenbaru = 0;
        for (int a = 0; a < data.length; a++){
            for (int b = 0; b < data[0].length; b++){
                System.out.print(data [a][b] + " ");
                jumlahbaru += data[a][b];
                elemenbaru++;
            }
        }
        double ratabaru = (double) jumlahbaru / elemenbaru;
        
        System.out.println("Jumlah setelah perubahan : " + jumlahbaru);
        System.out.println("Total elemen setelah perubahan : " + elemenbaru);
        System.out.println("Rata-rata baru : " + ratabaru);
        
        //jumlah elemen ganjil
        int ganjil = 0;
        for (int a = 0; a < data.length; a++){
            for (int b = 0; b < data[0].length; b++){
                if (b % 2 == 1){
                    ganjil += data[a][b];
                }
            }
        }
        System.out.println("Jumlah elemen dengan indeks kolom ganjil : " + ganjil);
    }
  
}
 