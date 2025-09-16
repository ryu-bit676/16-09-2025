public class TestNovel {
    public static void main(String[] args) {
        // Membuat beberapa objek Novel
        novel novel1 = new novel(12345, "Laskar Pelangi", "Andrea Hirata", "Drama", 75000);
        novel novel2 = new novel(67890, "Bumi Manusia", "Pramoedya Ananta Toer", "Sejarah", 85000);

        // Menampilkan data novel menggunakan method display()
        System.out.println("Daftar Novel:");
        novel1.display();
        novel2.display();

        // Coba ubah data salah satu novel pakai setter
        novel1.setPrice(80000);
        System.out.println("Setelah harga novel1 diubah:");
        novel1.display();
    }
}

    

