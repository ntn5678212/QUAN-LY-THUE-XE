import java.sql.Date;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;

public class chiTietHopDong {
    private String maChiTiet;
    private hopDong hopDong;
    private xe xeThue;
    private khachHang khachHang;
    private Date ngayTra;

    public void setHopDong(hopDong hd) { this.hopDong = hd; }
    public hopDong getHopDong() { return hopDong; }

    public void setXeThue(xe xeThue) { this.xeThue = xeThue; }
    public xe getXeThue() { return xeThue; }

    public void setKhachHang(khachHang kh) { this.khachHang = kh; }
    public khachHang getKhachHang() { return khachHang; }

    public void setNgayTra(Date ngayTra) { this.ngayTra = ngayTra; }
    public Date getNgayTra() { return ngayTra; }

    public void setMaChiTiet(String ma) { this.maChiTiet = ma; }
    public String getMaChiTiet() { return maChiTiet; }

    public double thanhTien() {
        if (xeThue == null || hopDong == null || ngayTra == null) return 0;
        LocalDate start = hopDong.getNgayLap().toLocalDate();
        LocalDate end = ngayTra.toLocalDate();
        long soNgay = ChronoUnit.DAYS.between(start, end) + 1;
        return soNgay * xeThue.tienThanhToanTrong1Ngay();
    }

    @Override
    public String toString() {
        NumberFormat nf = NumberFormat.getInstance(); // Định dạng số tiền
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); // Định dạng ngày

        return "Chi tiết: " + maChiTiet +
            ", Xe: " + (xeThue != null ? xeThue.gettenXe() : "Chưa chọn") +
            ", Loại xe: " + (xeThue != null ? xeThue.getClass().getSimpleName() : "Chưa chọn") +
            ", Biển số: " + (xeThue != null ? xeThue.getbienSoXe() : "Chưa chọn") +
            ", Ngày kết thúc: " + (ngayTra != null ? sdf.format(ngayTra) : "Chưa nhập") +
            ", Thành tiền: " + nf.format(thanhTien());
    }

}
