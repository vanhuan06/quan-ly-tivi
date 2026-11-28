package Television;

import java.util.ArrayList;
import java.util.List;

public class SmartTivi extends Tivi {
    private String heDieuHanh;
    private boolean ketNoiWifi;
    private final List<String> danhSachUngDung;

    public SmartTivi(String hangSanXuat, String maModel, double kichThuocInch,
                     String doPhanGiai, String heDieuHanh) {
        super(hangSanXuat, maModel, kichThuocInch, doPhanGiai);
        this.heDieuHanh = heDieuHanh;
        this.ketNoiWifi = false;
        this.danhSachUngDung = new ArrayList<>();
    }

    public void ketNoiMang(String tenWifi) {
        ketNoiWifi = true;
        System.out.println("Đã kết nối wifi: " + tenWifi);
    }

    public void caiDatUngDung(String tenApp) {
        if (!ketNoiWifi) {
            System.out.println("Cần kết nối wifi để cài đặt ứng dụng.");
            return;
        }
        if (danhSachUngDung.contains(tenApp)) {
            System.out.println("Ứng dụng " + tenApp + " đã được cài đặt.");
            return;
        }
        danhSachUngDung.add(tenApp);
        System.out.println("Đã cài đặt ứng dụng: " + tenApp);
    }

    public void moUngDung(String tenApp) {
        if (!isDangBat()) {
            System.out.println("Hãy bật tivi trước khi mở ứng dụng.");
        } else if (danhSachUngDung.contains(tenApp)) {
            System.out.println("Đang mở ứng dụng: " + tenApp);
        } else {
            System.out.println("Chưa cài đặt ứng dụng " + tenApp);
        }
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Hệ điều hành: " + heDieuHanh);
        System.out.println("Kết nối wifi: " + (ketNoiWifi ? "Có" : "Không"));
        System.out.println("Danh sách ứng dụng: " + danhSachUngDung);
    }

    public String getHeDieuHanh() { return heDieuHanh; }
    public void setHeDieuHanh(String heDieuHanh) { this.heDieuHanh = heDieuHanh; }

    public boolean isKetNoiWifi() { return ketNoiWifi; }

    public List<String> getDanhSachUngDung() { return danhSachUngDung; }
}