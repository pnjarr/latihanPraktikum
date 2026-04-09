import java.util.Scanner;

public class latihanPercabangan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //daftar member (nama, alamat, no hp)
        String namaMember= "", alamatMember="", noHPmember="";
        String jawab = "";

        //transaksi belanja
        String namaBarang ="";
        double harga=0.0, jumlah=0.0, total=0.0, diskon=0.0, grandTotal=0.0;


        //ditanyakan dulu mau daftar member atau tidak
        //berikan teks input
        System.out.println("Apakah ingin mendaftar member? (Y/T)");
        jawab = scanner.nextLine();

        //cek jawaban user, jawabannya Y atau T menggunakan IF
        //equals = case sensitive (perhatikan kapital/tidaknya)
        //equalsIgnoreCase = case non sensitive
        if (jawab.equalsIgnoreCase("Y")) { //cek String = equals/equalsIgnoreCase
            //contoh: jawab = Y/y
            //jawab Y
            System.out.println("Nama anda :");
            namaMember = scanner.nextLine();
            System.out.println("Alamat anda:");
            alamatMember = scanner.nextLine();
            System.out.println("no HP anda");
            noHPmember = scanner.nextLine();    
            
            System.out.println("Ingin lanjut berbelanja? (Y/T)");
            jawab = scanner.nextLine();
            if (jawab.equalsIgnoreCase("y")) {
                System.out.println("Nama Barang:");
                namaBarang = scanner.nextLine();
                System.out.println("Harga:");
                harga = scanner.nextDouble();
                System.out.println("Jumlah:");
                jumlah = scanner.nextDouble();
                total = harga * jumlah;
                System.out.println("Total harga: " + total);
                if (total > 100000.0) {
                    diskon = total * 0.05 * 0.02; // 10% discount
                } else if (total > 300000.0) {
                    diskon = total * 0.1 * 0.02;
                }
                grandTotal = total - diskon;
                System.out.println("Grand Total:" + grandTotal);
            
            } else {
            //jawab T
            System.out.println("Selamat Berbelanja");



            //komen : blok teks
            }
        }
    }
}