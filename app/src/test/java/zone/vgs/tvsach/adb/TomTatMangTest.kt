package zone.vgs.tvsach.adb

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Tóm tắt mạng gửi kèm báo lỗi (4.1.17): đủ số để tra, không lọt tên Wi-Fi / IP / MAC. */
class TomTatMangTest {
    private fun dump(ten: String = "NhaMinh", chu: String = "com.android.tv.settings") = """
mWifiInfo SSID: "$ten", BSSID: 11:22:33:44:55:66, MAC: 02:00:00:00:00:00, IP: /192.168.1.50, Supplicant state: COMPLETED, Wi-Fi standard: 5, RSSI: -61, Link speed: 433Mbps, Tx Link speed: 390Mbps, Max Supported Tx Link speed: 867Mbps, Rx Link speed: 200Mbps, Frequency: 5180MHz, Net ID: 1, Requesting package name: <none>"$ten"openMLO Information: , Is TID-To-Link negotiation supported by the AP: false
WifiConfigManager - Configured networks Begin ----
ID: 1 SSID: "$ten" PROVIDER-NAME: null BSSID: null
 cuid=1000 cname=$chu luid=1000
WifiConfigManager - Configured networks End ----
""".trimIndent()

    @Test fun duSo() = assertEquals("dns=hostname may-chu=adguard\nwifi: song=-61 toc-do=433 tan-so=5180 chu=cai-dat\nlan=khong\ninternet=co gio-tivi=1797732410",
        ThaoTacTv.tomTatMang("hostname", "dns.adguard-dns.com", dump(), "0", "1", "1797732410"))

    @Test fun khongLoThongTinRieng() {
        val s = ThaoTacTv.tomTatMang("hostname", "ma123.dns.nextdns.io", dump("Nha RSSI: -1, Link speed: 9Mbps", "com.ai.do"), "la", "x", "date: loi")
        for (cam in listOf("Nha", "192.168", "11:22", "02:00", "nextdns", "ma123", "com.ai.do")) assertFalse(cam, s.contains(cam))
        assertTrue(s, s.contains("song=-61 toc-do=433")); assertTrue(s, s.contains("may-chu=khac")); assertTrue(s, s.contains("chu=khac"))
        assertTrue(s, s.contains("lan=khong-ro")); assertTrue(s, s.contains("internet=khong-ro"))
    }

    @Test fun setupwraithGiuMang() =
        assertTrue(ThaoTacTv.tomTatMang("off", "null", dump(chu = "com.google.android.tungsten.setupwraith"), "0", "0", "1").let { it.contains("chu=setupwraith") && it.contains("internet=khong") && it.contains("may-chu=khong") })

    @Test fun khongCoWifi() = assertEquals("dns=mac-dinh may-chu=khong\nwifi: khong chu=khong-ro\nlan=co\ninternet=co gio-tivi=?",
        ThaoTacTv.tomTatMang("null", "", "", "1", "2", ""))
}
