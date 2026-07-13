public class MainWar {
    public static void main(String[] args) {
        SistemTiket sistem = new SistemTiket();

        // Membuat objek BotCalo
        BotCalo botA = new BotCalo(sistem, "Bot A");
        BotCalo botB = new BotCalo(sistem, "Bot B");
        BotCalo botC = new BotCalo(sistem, "Bot C");

        // Membuat thread
        Thread t1 = new Thread(botA, "Bot A");
        Thread t2 = new Thread(botB, "Bot B");
        Thread t3 = new Thread(botC, "Bot C");

        // Menjalankan thread
        t1.start();
        t2.start();
        t3.start();
    }
}