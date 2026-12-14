public class KiemTraHocLuc {
    public String hocLuc(double diem) {
        if(diem < 0.0 || diem > 10) {
            throw new IllegalArgumentException("Diem phai nam trong khoang tu 0 - 10");
        }
        if(diem >= 8.0) {
           return "Xuat sac";
        }
        else if(diem >= 6.0) {
            return "Gioi";
        }
        else if(diem >= 4.0) {
            return "Trung binh";
        }
        else {
            return "Yeu";
        }
    }
}
