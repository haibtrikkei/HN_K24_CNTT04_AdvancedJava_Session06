package demo_baitap_tulam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Bai1 extends Thread {
    private List<String> list;

    public Bai1() {
        list = Arrays.asList("Cường","Hà","Nam","Tiến","Đức","Quân","Minh","Dũng","Mạnh","Huyền","Linh","Đông");
    }

    @Override
    public void run() {
        Random rand = new Random();

        while (true) {
            int index = rand.nextInt(list.size());
            System.out.println("Tên ngẫu nhiên: "+list.get(index));

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
