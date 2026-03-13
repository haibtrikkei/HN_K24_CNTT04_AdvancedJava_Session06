package dong_bo_luong;

import java.util.Random;

public class LuongSinhSo extends Thread {
    private DataShared dataShared;

    public LuongSinhSo(DataShared dataShared) {
        this.dataShared = dataShared;
    }

    @Override
    public void run() {
        Random random = new Random();
        while (true) {
            synchronized (dataShared) {
                if(dataShared.getControl()==1){
                    //Nếu control = 1 thì Thread này làm
                    int number = random.nextInt(100);
                    dataShared.setNumber(number);

                    System.out.println("Thread 1 - Sinh số: "+dataShared.getNumber());

                    //thread này làm xong thì thay đổi biến điều khiển và chuyển trạng thái
                    dataShared.setControl(2);
                    dataShared.notify();
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }else{
                    //control != 1 thì thread này phải chờ
                    try {
                        dataShared.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }

    //Tạo phương thức đồng bộ
    public synchronized void sayHello(){
        System.out.println("Phương thức được đồng bộ!");
    }
}
