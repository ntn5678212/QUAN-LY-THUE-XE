import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.sql.Date;
import java.util.Scanner;
import java.io.*;

public  abstract class xe {
    protected String bienSoXe;
    protected String tenXe;
    protected String tienDatCoc;
    protected String trangThaiXe;

    public xe(){}

   public xe( String bienSoXe, String tenXe , String tienDatCoc, String trangThaiXe){
        this.bienSoXe=bienSoXe;
        this.tenXe=tenXe;
        this.tienDatCoc=tienDatCoc;
        this.trangThaiXe=trangThaiXe;
   }  
   public String getbienSoXe(){
    return bienSoXe;
   }
   public void setbienSoXe( String bienSoXe){
    this.bienSoXe=bienSoXe;
   }
   public String gettenXe(){
     return tenXe;
   }
   public void settenXe( String tenXe){
     this.tenXe=tenXe;
   }
   public String gettienDatCoc(){
     return tienDatCoc;
   }
   public void settienDatCoc( String tienDatCoc){
     this.tienDatCoc=tienDatCoc;
   }
   public String getTrangThaiXe(){
    return trangThaiXe;
   }
   public void setTrangThaiXe(String trangThaiXe){
    this.trangThaiXe=trangThaiXe;
   }

   public void nhap(){
     Scanner sc = new Scanner(System.in);
     System.out.println("nhap bien so xe:");
     bienSoXe=sc.nextLine();
     System.out.println("nhap ten xe:");
     tenXe=sc.nextLine();
     System.out.println("nhap tien dat coc:");
     tienDatCoc=sc.nextLine();
     System.out.println("nhập trạng thái hiện tại của xe:");
     trangThaiXe=sc.nextLine();
   }
    @Override
    public String toString() {
        return "Biển số: " + bienSoXe +
              ", Tên xe: " + tenXe +
              ", Tiền đặt cọc: " + tienDatCoc +
              ",trạng thái xe hiện tai:"+trangThaiXe;
                
    }
    public abstract double tienThanhToanTrong1Ngay();

}
