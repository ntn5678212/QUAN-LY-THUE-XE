import java.util.Scanner;
public class nhanVien extends User {
    private String chucVu;
    private double luong;
    public nhanVien(){}
    public nhanVien( String maUser, String tenUser , String soDienThoai, String email, String diaChi, int tuoi, String chucVu, double luong){
        super(maUser,tenUser,soDienThoai,email,diaChi,tuoi);
        this.chucVu=chucVu;
        this.luong=luong;
    }
    public String getchucVu(){
      return chucVu;  
    }
    public void setchucVu( String chucVu){
      this.chucVu=chucVu;
    }
    public double getluong(){
      return luong;  
    }
    public void setluong( double luong){
      this.luong=luong;
    }
     @Override
    public void nhap(){
        super.nhap();
        Scanner sc = new Scanner(System.in);
        System.out.println("nhap chuc vu:");
        chucVu=sc.nextLine();
        System.out.println("nhap luong:");
        luong=sc.nextDouble();
        sc.nextLine();
    }
    @Override
    public String toString(){
        return super.toString()+"chuc vu ="+chucVu+", luong ="+luong;
    }   
}