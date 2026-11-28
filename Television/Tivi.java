package Television;

public class Tivi {
    private String hangSanXuat;
    private String maModel;
    private double kichThuocInch;
    private String doPhanGiai;
    private boolean dangBat;
    private int amLuong;

    public Tivi(String hangSanXuat, String maModel, double kichThuocInch, String doPhanGiai) {
        this.hangSanXuat = hangSanXuat;
        this.maModel = maModel;
        this.kichThuocInch = kichThuocInch;
        this.doPhanGiai = doPhanGiai;
        this.dangBat = false;
        this.amLuong = 10;
    }

    public void batNguon() {
        dangBat = true;
        System.out.println("Tivi " + maModel + " đã bật.");
    }

    public void tatNguon() {
        dangBat = false;
        System.out.println("Tivi " + maModel + " đã tắt.");
    }

    public void chinhAmLuong(int mucAmLuong) {
        if (!dangBat) {
            System.out.println("Hãy bật tivi trước khi chỉnh âm lượng.");
            return;
        }
        setAmLuong(mucAmLuong);
        System.out.println("Âm lượng hiện tại: " + amLuong);
    }

    public void hienThiThongTin() {
        System.out.println("Hãng sản xuất: " + hangSanXuat);
        System.out.println("Mã model: " + maModel);
        System.out.println("Kích thước: " + kichThuocInch + " inch");
        System.out.println("Độ phân giải: " + doPhanGiai);
        System.out.println("Trạng thái: " + (dangBat ? "Đang bật" : "Đang tắt"));
        System.out.println("Âm lượng: " + amLuong);
    }

    public String getHangSanXuat() { return hangSanXuat; }
    public void setHangSanXuat(String hangSanXuat) { this.hangSanXuat = hangSanXuat; }

    public String getMaModel() { return maModel; }
    public void setMaModel(String maModel) { this.maModel = maModel; }

    public double getKichThuocInch() { return kichThuocInch; }
    public void setKichThuocInch(double kichThuocInch) { this.kichThuocInch = kichThuocInch; }

    public String getDoPhanGiai() { return doPhanGiai; }
    public void setDoPhanGiai(String doPhanGiai) { this.doPhanGiai = doPhanGiai; }

    public boolean isDangBat() { return dangBat; }

    public int getAmLuong() { return amLuong; }

    public void setAmLuong(int amLuong) {
        if (amLuong < 0) amLuong = 0;
        if (amLuong > 100) amLuong = 100;
        this.amLuong = amLuong;
    }
}