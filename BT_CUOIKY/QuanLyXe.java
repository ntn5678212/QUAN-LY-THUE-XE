import java.sql.Date; 
import java.util.*;
import java.io.*;
import java.text.NumberFormat;
public class QuanLyXe {
    private ArrayList<xe> dsXe; // Danh sách các xe

    public QuanLyXe() {
        dsXe = new ArrayList<>();
    }

    // ====== 1. Thêm xe mới ======
    public void themXe(xe x) {
        dsXe.add(x);
    }

    // ====== 2. Nhập danh sách xe ======
    public void nhapDanhSach() {
        Scanner sc = new Scanner(System.in);
        int chon;
        do {
            System.out.println("\n===== MENU NHẬP XE =====");
            System.out.println("1. Nhập xe du lịch");
            System.out.println("2. Nhập xe chở hàng");
            System.out.println("0. Thoát");
            System.out.print("Chọn loại xe: ");
            chon = sc.nextInt();
            sc.nextLine();

            xe x = null;
            switch (chon) {
                case 1:
                    x = new xeDuLich();
                    x.nhap();
                    themXe(x);
                    System.out.println("bạn đã thêm xe thành công!!");
                    break;
                case 2:
                    x = new xeChoHang();
                    x.nhap();
                    themXe(x);
                    System.out.println("bạn đã thêm xe thành công!!");
                    break;
                case 0:
                    System.out.println("Thoát nhập xe!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 0);
    }
    public void xuatDanhSach() {
        System.out.println("\n===== DANH SÁCH XE =====");
        if (dsXe.isEmpty()) {
            System.out.println("Danh sách xe trống!");
            return;
        }
         NumberFormat nf = NumberFormat.getInstance();
        for (xe x : dsXe) {
            System.out.println(x);
             System.out.println("→ Tiền thanh toán trong 1 ngày : " + nf.format(x.tienThanhToanTrong1Ngay()));
            System.out.println("-----------------------------------");
        }
    }
    public xe timXeTheoBienSo(String bienSo) {
        for (xe x : dsXe) {
            if (x.getbienSoXe().equalsIgnoreCase(bienSo)) {
                return x;
            }
        }
        return null;
    }
    public boolean xoaXe(String bienSo) {
        xe x = timXeTheoBienSo(bienSo);
        if (x != null) {
            dsXe.remove(x);
            System.out.println("Đã xóa xe có biển số: " + bienSo);
            return true;
        }
        System.out.println("Không tìm thấy xe có biển số: " + bienSo);
        return false;
    }
    public double tinhTongTien() {
        double tong = 0;
        for (xe x : dsXe) {
            tong += x.tienThanhToanTrong1Ngay();
        }
        return tong;
    }
    public void menuQuanLyXe() {
    Scanner sc = new Scanner(System.in);
    int chon;

    do {
        System.out.println("\n===== MENU QUẢN LÝ XE =====");
        System.out.println("1. Nhập thêm xe");
        System.out.println("2. Xuất danh sách xe");
        System.out.println("3. Tìm xe theo biển số");
        System.out.println("4. Xóa xe theo biển số");
        System.out.println("0. Thoát");
        System.out.print("Chọn: ");

        chon = Integer.parseInt(sc.nextLine());

        switch (chon) {
            case 1 -> nhapDanhSach();
            case 2 -> xuatDanhSach();
            case 3 -> {
                System.out.print("Nhập biển số cần tìm: ");
                String bien = sc.nextLine();
                xe x = timXeTheoBienSo(bien);
                if (x != null) System.out.println("Tìm thấy: " + x);
                else System.out.println("Không tìm thấy!");
            }
            case 4 -> {
                System.out.print("Nhập biển số cần xóa: ");
                String bien = sc.nextLine();
                xoaXe(bien);
            }
            case 0 -> System.out.println("Thoát quản lý xe!");
            default -> System.out.println("Lựa chọn không hợp lệ!");
        }

    } while (chon != 0);
}

}
