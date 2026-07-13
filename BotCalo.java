public class BotCalo implements Runnable {
    private SistemTiket sistemTarget;
    private String namaBot;

    public BotCalo(SistemTiket sistemTarget, String namaBot) {
        this.sistemTarget = sistemTarget;
        this.namaBot = namaBot;
    }

    @Override
    public void run() {
        sistemTarget.beliTiket(4, namaBot);
    }
}