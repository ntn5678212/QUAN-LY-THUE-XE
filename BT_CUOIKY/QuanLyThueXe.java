import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.sql.Date;
import java.util.Scanner;

public class QuanLyThueXe implements IreadWrite {
    public ArrayList<hopDong> getDsHopDong() { return dsHopDong; }
    private ArrayList<hopDong> dsHopDong;
    private QuanLyXe quanLyXe;

    public QuanLyThueXe(QuanLyXe qlx) {
        this.quanLyXe = qlx;
        this.dsHopDong = new ArrayList<>();
    }
    public hopDong themHopDong(String maHD) {
        hopDong hd = new hopDong(maHD);
        Scanner sc = new Scanner(System.in);

        // Nhập ngày lập hợp đồng chung
         while (true) {
    try {
        System.out.print("Nhập ngày lập hợp đồng (yyyy-mm-dd): ");
        Date ngayLap = Date.valueOf(sc.nextLine());
        Date today = Date.valueOf(java.time.LocalDate.now());

        if (ngayLap.after(today) ) {
            System.out.println(" Ngày lập phải nhỏ hơn ngày hiện tại!");
            continue;
        }

        hd.setNgayLap(ngayLap);
        break;

    } catch (Exception e) {
        System.out.println("Ngày không hợp lệ, nhập lại!");
    }
}


        // Nhập thông tin khách hàng
        System.out.println("=== NHẬP THÔNG TIN KHÁCH HÀNG ===");
        khachHang kh = new khachHang();
        kh.nhap();
        hd.setKhachHang(kh);

        // Nhập số lượng chi tiết hợp đồng
        int soChiTiet;

        while (true) {
            try {
                System.out.print("Nhập số chi tiết hợp đồng cần thêm: ");
                soChiTiet = Integer.parseInt(sc.nextLine());
                if (soChiTiet <= 0) {
                    System.out.println(" Số chi tiết phải > 0!");
                    continue;
                }
                break;
            } catch (Exception e) {
                System.out.println(" Vui lòng nhập số nguyên hợp lệ!");
            }
        }

        for (int i = 0; i < soChiTiet; i++) {
            chiTietHopDong cthd = new chiTietHopDong();
            System.out.println("=== Chi tiết hợp đồng " + (i + 1) + " ===");
            System.out.print("Nhập mã chi tiết: ");
            cthd.setMaChiTiet(sc.nextLine());
            cthd.setHopDong(hd);
            cthd.setKhachHang(kh);

            // Chọn xe thuê
            while (true) {
                System.out.print("Nhập biển số xe thuê: ");
                String bienSo = sc.nextLine();
                xe x = quanLyXe.timXeTheoBienSo(bienSo);
                if (x == null) {
                    System.out.println(" Không tìm thấy xe, nhập lại!");
                } else {
                    cthd.setXeThue(x);
                    break;
                }
            }

            // Nhập ngày kết thúc riêng cho từng chi tiết
            while (true) {
                try {
                    System.out.print("Nhập ngày trả (yyyy-mm-dd): ");
                    Date ngayTra = Date.valueOf(sc.nextLine());
                    if (ngayTra.before(hd.getNgayLap())) {
                        System.out.println(" Ngày trả phải sau ngày lập hợp đồng!");
                        continue;
                    }
                    cthd.setNgayTra(ngayTra);
                    break;
                } catch (Exception e) {
                    System.out.println(" Ngày không hợp lệ, nhập lại!");
                }
            }

            hd.themChiTiet(cthd);
        }

        dsHopDong.add(hd);
        return hd;
    }

    // ========================
    // 2. Thêm hợp đồng mẫu có sẵn (không nhập)
    // ========================
    public void themHopDong(hopDong hd) {
        if (hd != null) dsHopDong.add(hd);
    }

    // ========================
    // 3. Tìm hợp đồng theo mã
    // ========================
    public hopDong timHopDong(String maHD) {
        for (hopDong hd : dsHopDong) {
            if (hd.getMaHD().equalsIgnoreCase(maHD)) return hd;
        }
        return null;
    }

    // ========================
    // 4. Xóa hợp đồng
    // ========================
    public boolean xoaHopDong(String maHD) {
        hopDong hd = timHopDong(maHD);
        if (hd != null) {
            dsHopDong.remove(hd);
            System.out.println("Đã xóa hợp đồng: " + maHD);
            return true;
        }
        System.out.println("Không tìm thấy hợp đồng!");
        return false;
    }
    public HoaDon xuLyHoaDon(String maHD) {
        hopDong hd = timHopDong(maHD);
        if (hd == null) {
            System.out.println("Không tìm thấy hợp đồng!");
            return null;
        }
        return new HoaDon(hd); // HoaDon sẽ tính tổng từ tất cả chi tiết
    }

    public HoaDon thanhToanHopDong(String maHD) {
        hopDong hd = timHopDong(maHD);
        if (hd == null) {
            System.out.println("❌ Không tìm thấy hợp đồng!");
            return null;
        }
        if (hd.isDaThanhToan()) {
            System.out.println("⚠ Hợp đồng này đã thanh toán trước đó!");
            return null;
        }

        HoaDon hoaDon = xuLyHoaDon(maHD);
        if (hoaDon == null) return null;

        Scanner sc = new Scanner(System.in);
        Payment payment = null;

        System.out.println("=== CHỌN PHƯƠNG THỨC THANH TOÁN ===");
        System.out.println("1. Ví điện tử");
        System.out.println("2. Thẻ ngân hàng");

        int chon;
        while (true) {
            try {
                chon = Integer.parseInt(sc.nextLine());
                if (chon == 1 || chon == 2) break;
                System.out.println("Chọn 1 hoặc 2!");
            } catch (Exception e) { System.out.println("Nhập số hợp lệ!"); }
        }

        if (chon == 1) {
            System.out.print("Nhập số dư ví: ");
            double balance = Double.parseDouble(sc.nextLine());
            payment = new EWalletPayment(balance);
        } else {
            System.out.print("Nhập số thẻ: ");
            String cardNumber = sc.nextLine();
            payment = new CardPayment(cardNumber);
        }

        boolean success = payment.pay(hoaDon.getTongTien());
        if (success) {
            hoaDon.setPayment(payment);
            hd.setDaThanhToan(true);
            System.out.println("✅ Thanh toán thành công!");
        } else {
            System.out.println("❌ Thanh toán thất bại!");
        }

        return hoaDon;
    }
    public void xuatTatCaHopDong() {
        if (dsHopDong.isEmpty()) {
            System.out.println("Danh sách hợp đồng trống!");
            return;
        }
        for (hopDong hd : dsHopDong) {
            System.out.println(hd);
        }
    }

    public void quanLyHopDong() {
        Scanner sc = new Scanner(System.in);
        int chon = -1;

        do {
            System.out.println("\n===== QUẢN LÝ HỢP ĐỒNG =====");
            System.out.println("1. Tạo hợp đồng mới");
            System.out.println("2. Tìm hợp đồng theo mã");
            System.out.println("3. Xóa hợp đồng");
            System.out.println("4. Thanh toán hợp đồng");
            System.out.println("5. Quay lại menu chính");
            System.out.print("Chọn: ");

            try { chon = Integer.parseInt(sc.nextLine().trim()); } 
            catch (Exception e) { System.out.println("Vui lòng nhập số hợp lệ!"); continue; }

            switch (chon) {
                case 1 -> {
                    System.out.print("Nhập mã hợp đồng: ");
                    String maHD = sc.nextLine().trim();
                    if (timHopDong(maHD) != null) {
                        System.out.println("❌ Mã hợp đồng đã tồn tại!");
                        break;
                    }
                    hopDong hd = themHopDong(maHD);
                    System.out.println("\nTạo hợp đồng thành công:");
                    System.out.println(hd);
                    // Hỏi người dùng có muốn thanh toán luôn không
                    System.out.print("Bạn có muốn thanh toán ngay? (y/n): ");
                    String t = sc.nextLine().trim();

                    if (t.equalsIgnoreCase("y")) {
                        HoaDon hoaDon = thanhToanHopDong(maHD);
                        if (hoaDon != null) hoaDon.xuat();
                    }
                }
                case 2 -> {
                    System.out.print("Nhập mã hợp đồng cần tìm: ");
                    String maHD = sc.nextLine().trim();
                    hopDong hd = timHopDong(maHD);
                    if (hd != null) System.out.println(hd);
                    else System.out.println("Không tìm thấy hợp đồng!");
                }
                case 3 -> {
                    System.out.print("Nhập mã hợp đồng cần xóa: ");
                    String maHD = sc.nextLine().trim();
                    xoaHopDong(maHD);
                }
                case 4 -> {
                    System.out.print("Nhập mã hợp đồng cần thanh toán: ");
                    String maHD = sc.nextLine().trim();
                    HoaDon hdThanhToan = thanhToanHopDong(maHD);
                    if (hdThanhToan != null) hdThanhToan.xuat();
                }
                case 5 -> System.out.println("Quay lại menu chính!");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (chon != 5);
    }

    
    @Override
    public void writeData() {
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(Filename))) {
        for (hopDong hd : dsHopDong) {
            String tenKH = (hd.getKhachHang() != null) ? hd.getKhachHang().gettenUser() : "";
            String cccd = (hd.getKhachHang() != null) ? hd.getKhachHang().getcccd() : "";

            // Ghi thông tin hợp đồng
            bw.write("HỢP ĐỒNG: " + hd.getMaHD());
            bw.newLine();
            bw.write("Ngày lập: " + hd.getNgayLap());
            bw.newLine();
            bw.write("Khách hàng: " + tenKH + " | CCCD: " + cccd);
            bw.newLine();
            bw.write("Đã thanh toán: " + hd.isDaThanhToan());
            bw.newLine();

            // Ghi chi tiết hợp đồng
            bw.write("---- Chi tiết hợp đồng ----");
            bw.newLine();
            for (chiTietHopDong cthd : hd.getDsChiTiet()) {
                bw.write("Mã chi tiết: " + cthd.getMaChiTiet() +
                         " | Xe thuê: " + cthd.getXeThue().getbienSoXe() +
                         " | Ngày trả: " + cthd.getNgayTra());
                bw.newLine();
            }
            bw.write("========================================");
            bw.newLine();
        }
        System.out.println("✔ Ghi file thành công!");
    } catch (Exception e) {
        System.out.println("❌ Lỗi ghi file: " + e.getMessage());
    }
}


@Override
public void readData() {
    dsHopDong.clear();
    java.io.File file = new java.io.File(Filename);
    if (!file.exists()) {
        System.out.println("Bắt đầu đọc file!");
        return; // kết thúc hàm, dsHopDong vẫn rỗng
    }

    try (BufferedReader br = new BufferedReader(new java.io.FileReader(Filename))) {
        String line;
        hopDong hd = null;

        while ((line = br.readLine()) != null) {
            String[] arr = line.split(";");
            if (arr[0].equals("CT")) {
                // Chi tiết hợp đồng
                if (hd != null) {
                    chiTietHopDong cthd = new chiTietHopDong();
                    cthd.setMaChiTiet(arr[1]);
                    cthd.setXeThue(quanLyXe.timXeTheoBienSo(arr[2]));
                    cthd.setNgayTra(Date.valueOf(arr[3]));
                    cthd.setHopDong(hd);
                    hd.themChiTiet(cthd);
                }
            } else {
                // Hợp đồng
                String maHD = arr[0];
                Date ngayLap = Date.valueOf(arr[1]);
                String tenKH = arr[2];
                String cccd = arr[3];
                boolean daThanhToan = Boolean.parseBoolean(arr[4]);

                khachHang kh = new khachHang();
                kh.settenUser(tenKH);
                kh.setcccd(cccd);

                hd = new hopDong(maHD);
                hd.setNgayLap(ngayLap);
                hd.setKhachHang(kh);
                hd.setDaThanhToan(daThanhToan);

                dsHopDong.add(hd);
            }
        }
        System.out.println("✔ Đọc file thành công!");
    } catch (Exception e) {
        System.out.println("❌ Lỗi đọc file: " + e.getMessage());
    }
}

}
