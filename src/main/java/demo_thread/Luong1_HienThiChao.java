package demo_thread;

public class Luong1_HienThiChao extends Thread{
    @Override
    public void run() {
        while(true){
            System.out.println("Chào các bạn lớp K24-CNTT02");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
