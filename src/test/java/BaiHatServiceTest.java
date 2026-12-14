import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {
    private BaiHatService service;

    @BeforeEach
    public void setUp() {
        service = new BaiHatService();
    }

    // Bien HL: 2.5, 2.6, 6.9, 7.0
    @Test
    public void HL_themBH_bien25() {
        BaiHat bhMoi = new BaiHat("BH001", "Noi nay co anh", "Son Tung MTP", 2.50f, "VPop");
        assertTrue(service.themBH(bhMoi));
    }
    @Test
    public void HL_themBH_bien26() {
        BaiHat bhMoi = new BaiHat("BH001", "Noi nay co anh", "Son Tung MTP", 2.60f, "VPop");
        assertTrue(service.themBH(bhMoi));
    }
    @Test
    public void HL_themBH_bien69() {
        BaiHat bhMoi = new BaiHat("BH001", "Noi nay co anh", "Son Tung MTP", 6.90f, "VPop");
        assertTrue(service.themBH(bhMoi));
    }
    @Test
    public void HL_themBH_bien70() {
        BaiHat bhMoi = new BaiHat("BH001", "Noi nay co anh", "Son Tung MTP", 7.00f, "VPop");
        assertTrue(service.themBH(bhMoi));
    }

    // Bien KHL: 2.4, 7.1
    @Test
    public void KHL_themBH_bien24() {
        BaiHat bhMoi = new BaiHat("BH001", "Noi nay co anh", "Son Tung MTP", 2.4f, "VPop");
        assertThrows(IllegalArgumentException.class, ()-> service.themBH(bhMoi));
    }
    @Test
    public void KHL_themBH_bien71() {
        BaiHat bhMoi = new BaiHat("BH001", "Noi nay co anh", "Son Tung MTP", 7.1f, "VPop");
        assertThrows(IllegalArgumentException.class, ()-> service.themBH(bhMoi));
    }

    // Validate ds BH ko dc null
    @Test
    public void KHL_themBH_null() {
        assertThrows(IllegalArgumentException.class, ()-> service.themBH(null));
    }

    // Validate cac truong ko dc de trong
    @Test
    public void KHL_themBH_maTrong() {
        BaiHat bhMoi = new BaiHat("", "Noi nay co anh", "Son Tung MTP", 5.0f, "VPop");
        assertThrows(IllegalArgumentException.class,()-> service.themBH(bhMoi));
    }
    @Test
    public void KHL_themBH_tenTrong() {
        BaiHat bhMoi = new BaiHat("BH001", "", "Son Tung MTP", 5.0f, "VPop");
        assertThrows(IllegalArgumentException.class,()-> service.themBH(bhMoi));
    }
    @Test
    public void KHL_themBH_tenCaSiTrong() {
        BaiHat bhMoi = new BaiHat("BH001", "Noi nay co anh", "", 5.0f, "VPop");
        assertThrows(IllegalArgumentException.class,()-> service.themBH(bhMoi));
    }
    @Test
    public void KHL_themBH_theLoaiTrong() {
        BaiHat bhMoi = new BaiHat("BH001", "Noi nay co anh", "Son Tung MTP", 5.0f, "");
        assertThrows(IllegalArgumentException.class,()-> service.themBH(bhMoi));
    }

    // Validate ma ko dc trung khi them
    @Test
    public void KHL_themBH_maTrung() {
        BaiHat bhMoi1 = new BaiHat("BH001", "Noi nay co anh", "Son Tung MTP", 5.0f, "VPop");
        assertTrue(service.themBH(bhMoi1));
        BaiHat bhMoi2 = new BaiHat("BH001", "Noi nay co anh", "Son Tung MTP", 5.0f, "VPop");
        assertThrows(IllegalArgumentException.class, ()-> service.themBH(bhMoi2));
    }

    // EP HL: 5.5
    @Test
    public void HL_themBH_EP55() {
        BaiHat bhMoi = new BaiHat("BH001", "Noi nay co anh", "Son Tung MTP", 5.50f, "VPop");
        assertTrue(service.themBH(bhMoi));
    }

    // EP KHL: 10
    @Test
    public void KHL_themBH_EP10() {
        BaiHat bhMoi = new BaiHat("BH001", "Noi nay co anh", "Son Tung MTP", 10.00f, "VPop");
        assertThrows(IllegalArgumentException.class, ()-> service.themBH(bhMoi));
    }
}