package dong_bo_luong;

import java.util.Random;

public class LuongKiemTraChanLe extends Thread {
    private DataShared dataShared;

    public LuongKiemTraChanLe(DataShared dataShared) {
        this.dataShared = dataShared;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (dataShared) {
                if(dataShared.getControl()==2){
                    //Nếu control = 2 thì Thread này làm
                    int n = dataShared.getNumber();
                    if(n%2==0){
                        System.out.println("Thread 2 - Kiểm tra: "+n+" là số chẵn");
                    }else{
                        System.out.println("Thread 2 - Kiểm tra: "+n+" không phải là số chẵn");
                    }

                    //thread này làm xong thì thay đổi biến điều khiển và chuyển trạng thái
                    dataShared.setControl(1);
                    dataShared.notify();
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }else{
                    //control != 2 thì thread này phải chờ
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
