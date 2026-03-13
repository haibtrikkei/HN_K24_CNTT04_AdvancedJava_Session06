package tao_voi_runnable;

import java.util.Random;

public class MoiGiayIn1SoNgauNhien implements Runnable {
    @Override
    public void run() {
        Random random = new Random();
        while(true){
            System.out.println("Số ngẫu nhiên: "+random.nextInt(100));

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
