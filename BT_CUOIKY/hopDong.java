import java.sql.Date;
import java.util.ArrayList;
import java.util.Scanner;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;

public class hopDong {
    private String maHD;
    private Date ngayLap; 
    private khachHang khachHang;
    private ArrayList<chiTietHopDong> dsChiTiet = new ArrayList<>();
    private boolean daThanhToan = false;
    public void themChiTiet(chiTietHopDong cthd) {
    if (cthd != null) {
        dsChiTiet.add(cthd);
    }
}
    public ArrayList<chiTietHopDong> getdsChiTiet() {
        return dsChiTiet;
    }
    public hopDong() 
    {}
    public hopDong(String maHD){
        this.maHD = maHD; 
    }
    public khachHang getKhachHang() {
    return khachHang;
    }

    public void setKhachHang(khachHang kh) {
        this.khachHang = kh;
    }
    public String getMaHD() { return maHD; }
    public void setMaHD(String maHD) { this.maHD = maHD; }
    public Date getNgayLap() { return ngayLap; }
    public void setNgayLap(Date ngayLap) { this.ngayLap = ngayLap; }
    public boolean isDaThanhToan() { return daThanhToan; }
    public void setDaThanhToan(boolean daThanhToan) { this.daThanhToan = daThanhToan; }
    public ArrayList<chiTietHopDong> getDsChiTiet() { return dsChiTiet; }

    // ===== NHẬP HỢP ĐỒNG + CHI TIẾT =====
    public void nhap(QuanLyXe quanLyXe) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số lượng xe bạn cần thuê: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- NHẬP CHI TIẾT HỢP ĐỒNG " + (i+1) + " ---");
            chiTietHopDong ct = new chiTietHopDong();
            ct.setHopDong(this);

            System.out.print("Nhập mã chi tiết hợp đồng: ");
            ct.setMaChiTiet(sc.nextLine().trim());

            while (true) {
                System.out.print("Nhập biển số xe thuê: ");
                String bienSo = sc.nextLine().trim();
                xe x = quanLyXe.timXeTheoBienSo(bienSo);
                if (x != null) {
                    ct.setXeThue(x);
                    break;
                } else System.out.println("❌ Không tìm thấy xe, nhập lại!");
            }

            khachHang kh = new khachHang();
            kh.nhap();
            ct.setKhachHang(kh);

            while (true) {
                try {
                    System.out.print("Nhập ngày kết thúc thuê (yyyy-mm-dd): ");
                    Date ngayTra = Date.valueOf(sc.nextLine());
                    if (ngayTra.before(ngayLap)) {
                        System.out.println("❌ Ngày kết thúc phải sau ngày bắt đầu!");
                        continue;
                    }
                    ct.setNgayTra(ngayTra);
                    break;
                } catch (Exception e) {
                    System.out.println("❌ Ngày không hợp lệ, nhập lại!");
                }
            }

            dsChiTiet.add(ct);
        }
    }

    // ===== TỔNG TIỀN HỢP ĐỒNG =====
    public double tongTien() {
        double tong = 0;
        for (chiTietHopDong ct : dsChiTiet) {
            tong += ct.thanhTien();
        }
        return tong;
    }
    @Override
    public String toString() {
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String thongTin =
            "Mã hợp đồng: " + maHD +
            ", Ngày bắt đầu: " + sdf.format(ngayLap) +
            ", Khách hàng: " + (khachHang != null ? khachHang.gettenUser() : "Chưa có") +
            ", SĐT: " + (khachHang != null ? khachHang.getsoDienThoai() : "Chưa có") +
            ", CCCD: " + (khachHang != null ? khachHang.getcccd() : "Chưa có") +
            ", Tổng tiền: " + NumberFormat.getInstance().format(tongTien()) +
            ", Trạng thái: " + (daThanhToan ? "ĐÃ THANH TOÁN" : "CHƯA THANH TOÁN") +
            "\nChi tiết hợp đồng:\n";

        for (chiTietHopDong ct : dsChiTiet) {
            thongTin += ct + "\n";
        }

        return thongTin;
    }

}
