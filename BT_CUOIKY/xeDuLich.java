import java.time.temporal.ChronoUnit;
import java.sql.Date;
import java.util.Scanner;

public class xeDuLich extends xe {
    private int soChoNgoi;

    public xeDuLich() {}

    public xeDuLich(String bienSoXe, String tenXe, String tienDatCoc, String trangThaiXe,int soChoNgoi) {
        super(bienSoXe, tenXe, tienDatCoc,trangThaiXe);
        this.soChoNgoi = soChoNgoi;
    }

    public int getSoChoNgoi() {
         return soChoNgoi; 
    }
    public void setSoChoNgoi(int soChoNgoi) {
         this.soChoNgoi = soChoNgoi; 
    }
@Override
public double tienThanhToanTrong1Ngay(){
    double donGia;
    if(soChoNgoi<=4)
        return 400000;
    else if( soChoNgoi>4 && soChoNgoi<=7)
        return 600000;
    else if(soChoNgoi>7 && soChoNgoi<=12)
        return 700000;
    else  
       return 1000000;  
   
}
    @Override
    public void nhap(){
        super.nhap();
        Scanner sc= new Scanner(System.in);
        System.out.println("nhap so cho ngoi cua xe nay:");
        soChoNgoi=sc.nextInt();
    }
    @Override
    public String toString(){
        return super.toString()
         + ", sochongoi=" +soChoNgoi ;
    }
}