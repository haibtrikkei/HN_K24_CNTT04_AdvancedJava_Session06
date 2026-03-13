package dong_bo_luong;

public class Run_DongBoLuong {
    public static void main(String[] args) {
        DataShared data = new DataShared();

        LuongKiemTraChanLe luong2 = new  LuongKiemTraChanLe(data);
        LuongSinhSo luong1 = new  LuongSinhSo(data);

        luong2.start();
        luong1.start();
    }
}
