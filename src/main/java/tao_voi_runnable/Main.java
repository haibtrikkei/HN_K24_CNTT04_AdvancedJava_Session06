package tao_voi_runnable;

public class Main {
    public static void main(String[] args) {
        MoiGiayIn1SoNgauNhien obj = new MoiGiayIn1SoNgauNhien();
        Thread t1 = new Thread(obj);

        t1.start();
    }
}
