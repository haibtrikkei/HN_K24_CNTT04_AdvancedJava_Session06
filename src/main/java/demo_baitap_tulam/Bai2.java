package demo_baitap_tulam;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Bai2 extends Thread{
    private List<String> listNames;
    private List<String> listAddresses;

    public Bai2(){
        listNames = Arrays.asList("Cường","Hà","Nam","Tiến","Đức","Quân","Minh","Dũng","Mạnh","Huyền","Linh","Đông");
        listAddresses = Arrays.asList("Thái Nguyên","Quảng Nam","Hải Phòng","Ninh Bình","Hà Nội","Tuyên Quang","Quảng Ninh","Phú Thọ","Hưng Yên","Hà Nội","TP Hồ Chí Minh","Nghệ An");
    }

    @Override
    public void run() {
        Random rand = new Random();
        while(true){
            int index = rand.nextInt(listNames.size());
            System.out.println("Chào bạn: "+listNames.get(index)+" đến từ: "+listAddresses.get(index));
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
