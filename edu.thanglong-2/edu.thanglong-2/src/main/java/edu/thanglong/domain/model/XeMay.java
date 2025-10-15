package edu.thanglong.domain.model;

import java.util.Objects;

public class XeMay {
    private String bks;           // biển kiểm soát – khóa chính
    private String mauXe;         // màu xe
    private String chuPhuongTien; // chủ phương tiện

    public XeMay() {
    }

    public XeMay(String bks, String mauXe, String chuPhuongTien) {
        this.bks = bks;
        this.mauXe = mauXe;
        this.chuPhuongTien = chuPhuongTien;
    }

    public String getBks() {
        return bks;
    }

    public void setBks(String bks) {
        this.bks = bks;
    }

    public String getMauXe() {
        return mauXe;
    }

    public void setMauXe(String mauXe) {
        this.mauXe = mauXe;
    }

    public String getChuPhuongTien() {
        return chuPhuongTien;
    }

    public void setChuPhuongTien(String chuPhuongTien) {
        this.chuPhuongTien = chuPhuongTien;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof XeMay)) return false;
        XeMay xeMay = (XeMay) o;
        return Objects.equals(bks, xeMay.bks);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bks);
    }

    @Override
    public String toString() {
        return "XeMay{" +
                "bks='" + bks + '\'' +
                ", mauXe='" + mauXe + '\'' +
                ", chuPhuongTien='" + chuPhuongTien + '\'' +
                '}';
    }
}
