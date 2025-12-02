    import java.sql.Date;
    import java.util.Scanner;

    public class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            QuanLyXe qlXe = new QuanLyXe();
            QuanLyThueXe qlThueXe = new QuanLyThueXe(qlXe);

            // ========================
            // THÊM XE MẪU (TỔNG 7 XE)
            // ========================
            qlThueXe.readData();
            qlXe.themXe(new xeDuLich("43A-67890", "Honda Civic", "1200000", "xe moi", 9));
            qlXe.themXe(new xeDuLich("79A-67190", "Toyota Camry", "1500000", "xe moi nhap", 7));
            qlXe.themXe(new xeDuLich("12A-67900", "Mazda 6", "1300000", "xe cu da qua su dung", 8));
            qlXe.themXe(new xeChoHang("43C-12345", "Ford Transit", "2000000", "xe da chay dc 100km", 100));
            qlXe.themXe(new xeDuLich("92A-67910", "Kia Morning", "1000000", "xe moi", 5));
            qlXe.themXe(new xeChoHang("79C-12346", "Mercedes Sprinter", "2500000", "xe cho hang cao cap", 80));
            qlXe.themXe(new xeDuLich("43A-67920", "Hyundai Elantra", "1400000", "xe moi", 8));

            // ========================
            // THÊM 2 HỢP ĐỒNG MẪU, MỖI HỢP ĐỒNG CÓ 2 CHI TIẾT
            // ========================
            // Hợp đồng 1
            hopDong hd1 = new hopDong("HD001");
            hd1.setNgayLap(Date.valueOf("2025-11-10"));
            khachHang kh1 = new khachHang("Nguyễn Văn A","0392800511", "123456789012");
            hd1.setKhachHang(kh1);
            hd1.setDaThanhToan(true);

            chiTietHopDong cthd11 = new chiTietHopDong();
            cthd11.setMaChiTiet("CT001");
            cthd11.setHopDong(hd1);
            cthd11.setKhachHang(kh1);
            cthd11.setXeThue(qlXe.timXeTheoBienSo("43A-67890"));
            cthd11.setNgayTra(Date.valueOf("2025-11-12"));

            chiTietHopDong cthd12 = new chiTietHopDong();
            cthd12.setMaChiTiet("CT002");
            cthd12.setHopDong(hd1);
            cthd12.setKhachHang(kh1);
            cthd12.setXeThue(qlXe.timXeTheoBienSo("79A-67190"));
            cthd12.setNgayTra(Date.valueOf("2025-11-13"));

            hd1.themChiTiet(cthd11);
            hd1.themChiTiet(cthd12);
            qlThueXe.themHopDong(hd1);

            // Hợp đồng 2
            hopDong hd2 = new hopDong("HD002");
            hd2.setNgayLap(Date.valueOf("2025-11-11"));
            khachHang kh2 = new khachHang("Trần Thị B","0384235214", "987654321987");
            hd2.setKhachHang(kh2);

            chiTietHopDong cthd21 = new chiTietHopDong();
            cthd21.setMaChiTiet("CT003");
            cthd21.setHopDong(hd2);
            cthd21.setKhachHang(kh2);
            cthd21.setXeThue(qlXe.timXeTheoBienSo("43A-67920"));
            cthd21.setNgayTra(Date.valueOf("2025-11-14"));

            chiTietHopDong cthd22 = new chiTietHopDong();
            cthd22.setMaChiTiet("CT004");
            cthd22.setHopDong(hd2);
            cthd22.setKhachHang(kh2);
            cthd22.setXeThue(qlXe.timXeTheoBienSo("79C-12346"));
            cthd22.setNgayTra(Date.valueOf("2025-11-15"));

            hd2.themChiTiet(cthd21);
            hd2.themChiTiet(cthd22);
            qlThueXe.themHopDong(hd2);
            // ========================
            // TỰ ĐỘNG ĐỌC DỮ LIỆU HỢP ĐỒNG
            // ========================
            

            int chon;
            do {
                System.out.println("\n===== MENU QUẢN LÝ THUÊ XE =====");
                System.out.println("1. Quản lý xe cho thuê");
                System.out.println("2. Quản lý hợp đồng");
                System.out.println("0. Thoát chương trình");
                System.out.print("Chọn: ");

                String line = sc.nextLine();
                if (line.isEmpty()) continue;

                try {
                    chon = Integer.parseInt(line.trim());
                } catch (Exception e) {
                    System.out.println("Vui lòng nhập số hợp lệ!");
                    continue;
                }

                switch (chon) {
                    case 1 -> qlXe.menuQuanLyXe();  
                    case 2 -> {qlThueXe.xuatTatCaHopDong();
                            qlThueXe.quanLyHopDong();}           
                    case 0 -> {
                        System.out.print("Bạn có muốn lưu dữ liệu hợp đồng trước khi thoát không? (y/n): ");
                        String save = sc.nextLine().trim();
                        if(save.equalsIgnoreCase("y")) {
                            qlThueXe.writeData();
                        }
                        System.out.println("Thoát chương trình. Cảm ơn!");
                        return; // thoát khỏi main
                    }
                    default -> System.out.println("Lựa chọn không hợp lệ!");
                }
            } while (true);
        }
    }
