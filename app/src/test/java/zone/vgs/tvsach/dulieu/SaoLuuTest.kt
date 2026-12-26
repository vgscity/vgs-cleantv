package zone.vgs.tvsach.dulieu

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Cờ "chờ kiểm tra Home sau khi khởi động lại" (4.1.19) phải sống qua bản sao lưu ghi trên điện thoại lẫn trên tivi. */
class SaoLuuTest {
    private fun sl() = BanSaoLuu(
        khoa = "k", ten = "HKC POLYTRON 2K", ip = "192.168.1.50", luc = 1, daTatTruoc = emptySet(),
        homeTruoc = "com.google.android.apps.tv.launcherx/.home.HomeActivity", dnsModeTruoc = "", dnsHostTruoc = "",
        truyCapTruoc = "", getprop = "", goiTruoc = emptyList(),
        daTatBoiApp = linkedSetOf("com.google.android.apps.tv.launcherx"),
        launcherDaCai = true, homeGocDaTat = "com.google.android.apps.tv.launcherx",
    )

    @Test fun coChoKiemHomeQuaJson() {
        val b = sl().apply { choKiemHome = true }
        val lai = BanSaoLuu.tuJson(b.toJson())
        assertTrue(lai.choKiemHome)
        assertEquals("com.google.android.apps.tv.launcherx", lai.homeGocDaTat)
    }

    @Test fun banCuKhongCoCoThiLaFalse() {
        val o = sl().toJson()
        assertFalse(o.has("choKiemHome"))
        assertFalse(BanSaoLuu.tuJson(o).choKiemHome)
    }
}
