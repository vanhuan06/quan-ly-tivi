package Television;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SMART TIVI ===");
        SmartTivi smart = new SmartTivi("Samsung", "QA55", 55, "4K", "Tizen");
        smart.batNguon();
        smart.chinhAmLuong(30);
        smart.ketNoiMang("Wifi_Nha");
        smart.caiDatUngDung("YouTube");
        smart.moUngDung("YouTube");
        smart.hienThiThongTin();

        System.out.println("\n=== TIVI QUANG CAO ===");
        TiviQuangCao qc = new TiviQuangCao("LG", "QC75", 75, "Full HD", 18, 2500);
        qc.batNguon();
        qc.datHuongManHinh(true);
        qc.henGioBatTat("07:00", "22:00");
        qc.hienThiThongTin();
    }
}