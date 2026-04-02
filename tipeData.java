public class tipeData {//blok class (ini komen. tidak dibaca oleh sistem)
    //blok main --> psvm + tab
    public static void main(String[] args) {
        //coding

        /*universitas dinamika membutuhkan aplikasi sederhana
        untuk mencatat biodata mahasiswa. apa saja variabel dan tipe
        data yang diperlukan?

        NIM --> string
        Nama --> string
        Alamat --> string
        No. HP --> string
        Jenis Kelamin --> string
        Program Studi --> string
        Dosen Wali --> string
        Sisa BOP --> int

        int : utk perhitungan/kalkulus angka
        */

        //1. Deklarasi variabel
        String nim = "25410100052";
        String nama = " Putri Shallisa";
        String alamat = " Wiyung, Surabaya";
        String noHp = " 08814962252";
        String jenisKelamin = " Perempuan";
        String programStudi = " Sistem Informasi";
        String dosenWali = " Bu Haryani";
        Integer sisaBop =  2000000;


        //2. Print nilai variabel --> sout + tab
        //cara 1 : print tanpa teks tambahan
        System.out.println(nim);

        //cara 2 : print dengan teks tambahan
        System.out.println("nim putri adalah" +nim+ " nama " +nama+ " alamat" +alamat+ " noHp" +noHp+
        " jenisKelamin" +jenisKelamin+ " programStudi" +programStudi+ " dosenWali" +dosenWali+ " sisaBop" +sisaBop);

        //dengan operator escape : \n (utk enter ke baris baru saat diprint)
        System.out.println("nim :" +nim+ "\nnama : " +nama+ "\nalamat : " +alamat+ "\nnoHp : " +noHp+ 
        "\njenisKelamin : " +jenisKelamin+ "\nprogramStudi : " +programStudi+ "\ndosenWali : " +dosenWali+
        "\nsisaBop " +sisaBop);

    
    }
}
