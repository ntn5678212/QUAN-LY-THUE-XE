import  java.sql.Date;
import java.util.Scanner;
public class xeChoHang extends xe {
    private double trongTai;
    public xeChoHang(){

    }
    public xeChoHang(String bienSoXe, String tenXe , String tienDatCoc, String trangThaiXe,double trongTai )
    {
        super(bienSoXe,tenXe,tienDatCoc,trangThaiXe);
        this.trongTai=trongTai;
    }
    public double gettrongTai(){
        return trongTai;
    }
    public void settrongTai(double trongTai){
        this.trongTai=trongTai;
    }
    @Override
    public double tienThanhToanTrong1Ngay(){
        return trongTai * 100000; // Tính tiền thanh toán dựa trên trọng tải ví dụ: 1 tấn =100k/1 ngày
    }
    @Override
    public void nhap(){
        super.nhap();
        Scanner sc= new Scanner(System.in);
        System.out.println("nhap trong tai cua xe cho hang( mặc định là tấn ) ");
        trongTai=sc.nextDouble();
    }
    @Override
     public String toString() {
        return super.toString() + ", Trọng tải: " + trongTai + " tấn";
    }
}
