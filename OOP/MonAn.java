package Cau2.OOP;

import java.util.Date;

public class MonAn
{
    private String maMon;
    private String tenMon;
    private int gia;
    private int thoigianCB;

    public MonAn(String maMon, String tenMon, int gia, int thoigianCB) {
        this.maMon = maMon;
        this.tenMon = tenMon;
        this.gia = gia;
        this.thoigianCB = thoigianCB;
    }

    public String getMaMon() {
        return maMon;
    }

    public void setMaMon(String maMon) {
        this.maMon = maMon;
    }

    public String getTenMon() {
        return tenMon;
    }

    public void setTenMon(String tenMon) {
        this.tenMon = tenMon;
    }

    public int getGia() {
        return gia;
    }

    public void setGia(int gia) {
        this.gia = gia;
    }

    public int getThoigianCB() {
        return thoigianCB;
    }

    public void setThoigianCB(int thoigianCB) {
        this.thoigianCB = thoigianCB;
    }

    @Override
    public String toString() {
        return "MonAn{" +
                "maMon='" + maMon + '\'' +
                ", tenMon='" + tenMon + '\'' +
                ", gia=" + gia +
                ", thoigianCB=" + thoigianCB +
                '}';
    }
}
