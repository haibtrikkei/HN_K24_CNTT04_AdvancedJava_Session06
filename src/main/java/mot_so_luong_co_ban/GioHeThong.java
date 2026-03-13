package mot_so_luong_co_ban;

import java.util.Calendar;

public class GioHeThong extends Thread {
    @Override
    public void run() {
        while (true) {
            Calendar calendar = Calendar.getInstance();
            System.out.println("Bây giờ là: "+calendar.get(Calendar.HOUR)+" giờ "+calendar.get(Calendar.MINUTE)+" phút "+calendar.get(Calendar.SECOND)+" giây");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
