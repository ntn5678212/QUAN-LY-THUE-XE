import java.util.Scanner;
public class User {
    protected String maUser;
    protected String tenUser;
    protected String soDienThoai;
    protected String email;
    protected String diaChi;
    protected int tuoi;
    public User(){}
    public User( String maUser, String tenUser , String soDienThoai, String email, String diaChi, int tuoi){
          this.maUser=maUser;
          this.tenUser=tenUser;
          this.soDienThoai=soDienThoai;
          this.email=email;
          this.diaChi=diaChi;
          this.tuoi=tuoi;
    }
    public String getmaUser(){
     return maUser;
    }
    public void setmaUser( String maUser){
     this.maUser=maUser;
    }
    public String gettenUser(){
      return tenUser;
    }
    public void settenUser( String tenUser){
      this.tenUser=tenUser;
    }
    public String getsoDienThoai(){
      return soDienThoai;
    }
    public void setsoDienThoai( String soDienThoai){
      this.soDienThoai=soDienThoai;
    }
    public String getemail(){
      return email;  
    }
    public void setemail( String email){
      this.email=email;
    }
    public String getdiaChi(){
      return diaChi;
    }
    public void setdiaChi(String diaChi){
      this.diaChi=diaChi;
    }
    public int gettuoi(){
      return tuoi;
    }
    public void settuoi( int tuoi){
      this.tuoi=tuoi;
    }
    public void nhap(){
      Scanner sc = new Scanner(System.in);
      System.out.println("nhap ma user:");
      maUser=sc.nextLine();
      System.out.println("nhap ten user:");
      tenUser=sc.nextLine();
      System.out.println("nhap so dien thoai cua khach hang:");
      while (true) {
        String sdt = sc.nextLine().trim();
        if (sdt.matches("\\d{10}")) {
            this.soDienThoai = sdt;
            break;
        }
        System.out.print(" SĐT phải gồm đúng 10 số! Nhập lại: ");
    }
    }
    public String toString(){
      return "ma user:"+maUser+", ten user:"+tenUser+", so dien thoai:"+soDienThoai+", email:"+email+", dia chi:"+diaChi+", tuoi:"+tuoi;
    }
}
