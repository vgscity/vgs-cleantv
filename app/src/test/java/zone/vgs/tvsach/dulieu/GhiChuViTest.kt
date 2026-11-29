package zone.vgs.tvsach.dulieu

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/** assets/ghi-chu-vi.json: ghi chú tiếng Việt cho các gói hay gặp (góp ý nguyenloc2312qt 26/11/2026). */
class GhiChuViTest {
    private fun tim(ten: String) = listOf(File("src/main/assets/$ten"), File("app/src/main/assets/$ten")).first { it.isFile }
    private val vi = JSONObject(tim("ghi-chu-vi.json").readText())
    private val du = DuLieu.docJson(tim("du-lieu.json").readText())

    @Test fun phuDu300GoiTatNhieuNhat() {
        val top = du.thongKe.entries.sortedByDescending { it.value.soMauTat }.take(300).map { it.key }
        val thieu = top.filter { !vi.has(it) }
        assertTrue("Thiếu ghi chú tiếng Việt: $thieu", thieu.size <= 10)
    }

    @Test fun ghiChuNgonVaKhongRong() {
        for (k in vi.keys()) {
            val g = vi.getString(k)
            assertTrue("$k rỗng", g.isNotBlank())
            assertTrue("$k quá dài (${g.length})", g.length <= 160)
        }
    }

    @Test fun moiKhoaLaTenGoiHopLe() {
        val sai = vi.keys().asSequence().filter { !Regex("^[A-Za-z0-9_]+(\\.[A-Za-z0-9_]+)+$").matches(it) }.toList()
        assertEquals(emptyList<String>(), sai)
    }
}
