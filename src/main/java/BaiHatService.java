import java.util.*;

public class BaiHatService {
    List<BaiHat> dsBaiHat = new ArrayList<>();

    public boolean themBH(BaiHat bh) {
        // Validate ds bai hat ko dc null
        if(bh == null) {
            throw new IllegalArgumentException("Ds bai hat ko dc null");
        }
        // Validate cac truong ko dc de trong
        if(bh.getMa() == null || bh.getMa().trim().isEmpty() ||
           bh.getTen() == null || bh.getTen().trim().isEmpty() ||
           bh.getTenCaSi() == null || bh.getTenCaSi().trim().isEmpty()||
           bh.getTheLoai() == null || bh.getTheLoai().trim().isEmpty()) {
            throw new IllegalArgumentException("Cac truong ko dc de trong");
        }
        // Validate ma bai hat ko dc trung khi them
        for (BaiHat item : dsBaiHat) {
            if(item.getMa().equals(bh.getMa())) {
                throw new IllegalArgumentException("Ma bh ko dc trung khi them" + bh.getMa());
            }
        }
        // Validate thoi luong bai hat
        if(bh.getThoiLuong() < 2.50f || bh.getThoiLuong() > 7.00f) {
          throw new IllegalArgumentException("Thoi luong bai hat phai nam trong khoang tu 2.5 - 7.0");
        }
        dsBaiHat.add(bh);
        return true;
    }
}