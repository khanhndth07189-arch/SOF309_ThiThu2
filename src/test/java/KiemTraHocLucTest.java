import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraHocLucTest {
    private KiemTraHocLuc kiemTraHocLuc;

    @BeforeEach
    public void setUp() {
        kiemTraHocLuc = new KiemTraHocLuc();
    }

    // Bien HL: Yeu: 0
    //          Trung binh: 4
    //          Gioi: 6
    //          Xuat sac: 8
    @Test
    public void HL_bien0() {
        assertEquals("Yeu", kiemTraHocLuc.hocLuc(0));
    }
    @Test
    public void HL_bien4() {
        assertEquals("Trung binh", kiemTraHocLuc.hocLuc(4));
    }
    @Test
    public void HL_bien6() {
        assertEquals("Gioi", kiemTraHocLuc.hocLuc(6));
    }
    @Test
    public void HL_bien8() {
        assertEquals("Xuat sac", kiemTraHocLuc.hocLuc(8));
    }

    // Bien KHL: -1, 11
    @Test
    public void KHL_bienAm1() {
        assertThrows(IllegalArgumentException.class, ()-> kiemTraHocLuc.hocLuc(-1));
    }
    @Test
    public void KHL_bien11() {
        assertThrows(IllegalArgumentException.class, ()-> kiemTraHocLuc.hocLuc(11));
    }

    // EP HL: 5
    @Test
    public void HL_EP5() {
        assertEquals("Trung binh", kiemTraHocLuc.hocLuc(5));
    }
    // EP KHL: 20
    @Test
    public void KHL_EP20() {
        assertThrows(IllegalArgumentException.class, ()-> kiemTraHocLuc.hocLuc(20));
    }
}