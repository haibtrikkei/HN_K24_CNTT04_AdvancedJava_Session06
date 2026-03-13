package demo_thread;

public class Luong2_GioiThieuThread extends Thread{
    @Override
    public void run() {
        while(true){
            System.out.println("Chào mừng các bạn đến với khái niệm thread");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
