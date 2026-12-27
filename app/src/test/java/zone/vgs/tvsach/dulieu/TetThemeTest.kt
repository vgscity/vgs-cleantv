package zone.vgs.tvsach.dulieu

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.time.LocalDate

/** Giao diện Tết: hẹn tắt đúng Rằm tháng Giêng của Tết đang tới (27/12/2026). */
class TetThemeTest {
    @Test fun truocTetHenRamThangGieng() = assertEquals("2027-02-20", hetTet(LocalDate.of(2026, 12, 27)))
    @Test fun dungRamVanCon() = assertEquals("2027-02-20", hetTet(LocalDate.of(2027, 2, 20)))
    @Test fun quaRamThiSangTetSau() = assertEquals("2028-02-09", hetTet(LocalDate.of(2027, 2, 21)))
    @Test fun sau2030KhongHen() = assertNull(hetTet(LocalDate.of(2030, 3, 1)))
    @Test fun themeGhiDaTet() {
        val th = THEMES.first { it.id == "tet" }
        assertEquals("tet", th.cauHinh["festival"])
    }
}
