import java.util.ArrayList;
import java.util.Locale;
import java.text.NumberFormat;
public class HoaDon {
    private hopDong hopDong;
    private ArrayList<chiTietHopDong> dsChiTiet;
    private Payment payment;
    private double tongTien;

    public HoaDon(hopDong hd) {
        this.hopDong = hd;
        this.dsChiTiet = hd.getDsChiTiet();
        this.tongTien = 0;
        for (chiTietHopDong ct : dsChiTiet) {
            this.tongTien += ct.thanhTien();
        }
    }

    public double getTongTien() { return tongTien; }
    public void setPayment(Payment payment) { this.payment = payment; }

    public void xuat() {
    NumberFormat nf = NumberFormat.getInstance(); // định dạng số tiền đễ tránh bị lỗi 
    System.out.println("\n===== HÓA ĐƠN THANH TOÁN =====");
    System.out.println("Mã hợp đồng: " + hopDong.getMaHD());
    for (chiTietHopDong ct : dsChiTiet) {
        System.out.println("Chi tiết: " + ct.getMaChiTiet() +
                           ", Xe: " + ct.getXeThue().gettenXe() +
                           ", Ngày kết thúc: " + ct.getNgayTra() +
                           ", Thành tiền: " + nf.format(ct.thanhTien()));
    }
    System.out.println("Tổng tiền: " + nf.format(tongTien));
    System.out.println("Phương thức thanh toán: " + 
        (payment != null ? payment.getClass().getSimpleName() : "Chưa thanh toán"));
    System.out.println("=================================\n");
}
}
