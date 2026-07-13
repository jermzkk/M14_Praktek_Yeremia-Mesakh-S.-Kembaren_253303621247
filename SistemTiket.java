public class SistemTiket {
    private int tiketTersedia = 10;

    // Menjelaskan mengapa synchronized diperlukan:
    // Keyword synchronized digunakan untuk mencegah race condition. 
    // Tanpa ini, beberapa thread dapat membaca nilai tiketTersedia yang sama secara bersamaan, 
    // melewati pengecekan if, dan melakukan pengurangan tiket secara tidak konsisten 
    // yang menyebabkan tiket menjadi minus (overbooked).
    public synchronized void beliTiket(int jumlah, String namaBot) {
        if (tiketTersedia >= jumlah) {
            try {
                // Simulasi loading server
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            tiketTersedia -= jumlah;
            System.out.println(namaBot + " berhasil membeli " + jumlah + " tiket. Sisa: " + tiketTersedia);
        } else {
            System.out.println(namaBot + " gagal membeli " + jumlah + " tiket. Sisa tiket tidak cukup (" + tiketTersedia + ")");
        }
    }
}