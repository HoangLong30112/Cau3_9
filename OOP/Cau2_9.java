package Cau2.OOP;

import java.util.ArrayList;
import java.util.Date;
import java.util.Random;

public class Cau2_9
{
    public static void main(String[] args) {
        // Danh sách món ăn
        ArrayList<MonAn> dsMonAn = new ArrayList<>();
        dsMonAn.add(new MonAn("MA01", "Bún đậu mắm tôm", 50000, 10));
        dsMonAn.add(new MonAn("MA02", "Hủ tiếu bò kho", 35000, 5));
        dsMonAn.add(new MonAn("MA03", "Cơm tấm sườn bì", 40000, 7));

        // Danh sách tài xế
        ArrayList<TaiXe> dsTaiXe = new ArrayList<>();
        dsTaiXe.add(new TaiXe("MATX01", "Hoàng Tuấn Long", "0383675275", 3));
        dsTaiXe.add(new TaiXe("MATX02", "Phạm Văn Linh", "0383675275", 8));
        dsTaiXe.add(new TaiXe("MATX03", "Nguyễn Thị Mai", "0369988776", 15));

        // Đặt món cho khách hàng
        ArrayList<MonAn> donDatHang = new ArrayList<>();
        donDatHang.add(dsMonAn.get(0));
        donDatHang.add(dsMonAn.get(2));

        // Chọn tài xế ngẫu nhiên
        Random rand = new Random();
        TaiXe randomTaixe = dsTaiXe.get(rand.nextInt(dsTaiXe.size()));

        // Tạo đơn hàng
        DonHang donHang = new DonHang("OD001", donDatHang, randomTaixe, 15000);

        // In hóa đơn
        donHang.hienThiHoaDon();
    }
}
