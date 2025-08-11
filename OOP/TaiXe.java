package Cau2.OOP;

public class TaiXe
{
    private String maTaiXe;
    private String hoTen;
    private String sdt;
    private int sochuyenGiao;

    public TaiXe(String maTaiXe, String hoTen, String sdt, int sochuyenGiao) {
        this.maTaiXe = maTaiXe;
        this.hoTen = hoTen;
        this.sdt = sdt;
        this.sochuyenGiao = sochuyenGiao;
    }

    public String getMaTaiXe() {
        return maTaiXe;
    }

    public void setMaTaiXe(String maTaiXe) {
        this.maTaiXe = maTaiXe;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public int getSochuyenGiao() {
        return sochuyenGiao;
    }

    public void setSochuyenGiao(int sochuyenGiao) {
        this.sochuyenGiao = sochuyenGiao;
    }

    @Override
    public String toString() {
        return "TaiXe{" +
                "maTaiXe='" + maTaiXe + '\'' +
                ", hoTen='" + hoTen + '\'' +
                ", sdt='" + sdt + '\'' +
                ", sochuyenGiao=" + sochuyenGiao +
                '}';
    }
}
