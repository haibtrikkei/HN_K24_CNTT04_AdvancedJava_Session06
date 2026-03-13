package demo_thread;

public class ChaySongSong {
    public static void main(String[] args) {
        Luong1_HienThiChao luong1 = new  Luong1_HienThiChao();
        Luong2_GioiThieuThread luong2 = new  Luong2_GioiThieuThread();

        luong1.start();
        luong2.start();
    }
}
