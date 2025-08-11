package Cau2.OOP;

import java.util.ArrayList;

public class DonHang
{
    private String maDon;
    private ArrayList<MonAn> dsMonAn;
    private TaiXe taiXe;
    private int tgGiao;
    private int phiGiaoHang;

    //Khai báo để biết là biến instance
    private int tongTienMonAn;

    public DonHang(String maDon, ArrayList<MonAn> dsMonAn, TaiXe taiXe, int phiGiaoHang) {
        this.maDon = maDon;
        this.dsMonAn = dsMonAn;
        this.taiXe = taiXe;
        this.phiGiaoHang = phiGiaoHang;
        tinhTongTien();
    }

    public void tinhTongTien(){
        tongTienMonAn = 0;
        int tgToiDa = 0;
        for (MonAn monan : dsMonAn) {
            tongTienMonAn = tongTienMonAn + monan.getGia();
            if (monan.getThoigianCB() > tgToiDa) {
                tgToiDa = monan.getThoigianCB();
            }
        }
        tgGiao = tgToiDa + 15;
    }

    public String getMaDon() {
        return maDon;
    }

    public void setMaDon(String maDon) {
        this.maDon = maDon;
    }

    public ArrayList<MonAn> getDsMonAn() {
        return dsMonAn;
    }

    public void setDsMonAn(ArrayList<MonAn> dsMonAn) {
        this.dsMonAn = dsMonAn;
    }

    public TaiXe getTaiXe() {
        return taiXe;
    }

    public void setTaiXe(TaiXe taiXe) {
        this.taiXe = taiXe;
    }

    public int getTgGiao() {
        return tgGiao;
    }

    public void setTgGiao(int tgGiao) {
        this.tgGiao = tgGiao;
    }

    public int getPhiGiaoHang() {
        return phiGiaoHang;
    }

    public void setPhiGiaoHang(int phiGiaoHang) {
        this.phiGiaoHang = phiGiaoHang;
    }

    public String xephangTaiXe(){
        if(taiXe.getSochuyenGiao() > 20){
            return "Xuất xắc";
        } if(taiXe.getSochuyenGiao() > 12){
            return "Tốt";
        }else if(taiXe.getSochuyenGiao() > 7){
            return "Khá";
        }
        return "Mới vào nghề";
    }

    public void hienThiHoaDon() {
        System.out.println("\n===== HÓA ĐƠN ĐƠN HÀNG =====");
        System.out.println("Mã đơn hàng: " + getMaDon());
        System.out.println("Tài xế giao hàng: " + getTaiXe());
        System.out.println("Hạng tài xế: " + xephangTaiXe());
        System.out.println("\nDanh sách món ăn:");
        for (MonAn d : dsMonAn) {
            System.out.println(" - " + d);
        }
        System.out.println("\nTổng tiền món ăn: " + tongTienMonAn + " đ");
        System.out.println("Phí giao hàng:    " + phiGiaoHang + " đ");
        System.out.println("---------------------------------");
        System.out.println("TỔNG CỘNG:        " + (tongTienMonAn + phiGiaoHang) + " đ");
        System.out.println("Thời gian giao dự kiến: " + tgGiao + " phút");
        System.out.println("=================================\n");
    }

}
