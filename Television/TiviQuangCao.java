package Television;

public class TiviQuangCao extends Tivi {
    private int gioHoatDongToiDa;
    private int doSangNits;
    private boolean xoayManHinhDoc;

    public TiviQuangCao(String hangSanXuat, String maModel, double kichThuocInch,
                        String doPhanGiai, int gioHoatDongToiDa, int doSangNits) {
        super(hangSanXuat, maModel, kichThuocInch, doPhanGiai);
        this.gioHoatDongToiDa = gioHoatDongToiDa;
        this.doSangNits = doSangNits;
        this.xoayManHinhDoc = false;
    }

    public void datHuongManHinh(boolean xoayDoc) {
        xoayManHinhDoc = xoayDoc;
        System.out.println("Hướng màn hình: " + (xoayDoc ? "Dọc" : "Ngang"));
    }

    public void henGioBatTat(String gioBat, String gioTat) {
        System.out.println("Đã hẹn giờ bật lúc " + gioBat + ", tắt lúc " + gioTat);
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Giờ hoạt động tối đa: " + gioHoatDongToiDa + " giờ");
        System.out.println("Độ sáng: " + doSangNits + " nits");
        System.out.println("Xoay màn hình dọc: " + (xoayManHinhDoc ? "Có" : "Không"));
    }

    public int getGioHoatDongToiDa() { return gioHoatDongToiDa; }
    public void setGioHoatDongToiDa(int gioHoatDongToiDa) { this.gioHoatDongToiDa = gioHoatDongToiDa; }

    public int getDoSangNits() { return doSangNits; }
    public void setDoSangNits(int doSangNits) { this.doSangNits = doSangNits; }

    public boolean isXoayManHinhDoc() { return xoayManHinhDoc; }
}