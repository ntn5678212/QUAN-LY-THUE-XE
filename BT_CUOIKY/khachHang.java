import java.util.Scanner;
public class khachHang extends User {
    private String cccd; 

    public khachHang()
    {}
   public khachHang(String tenUser, String soDienThoai,String cccd) {
    super(null, tenUser, soDienThoai , null, null, 0); // Các thông tin khác đặt mặc định là null hoặc 0
    this.cccd = cccd;
   }
    public String getcccd(){
      return cccd;  
    } 
    public void setcccd( String cccd){
      this.cccd=cccd;
    }
      @Override
    public void nhap(){
        super.nhap();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số CCCD: ");

        while (true) {
            String input = sc.nextLine().trim();

            // kiểm tra: phải đúng 12 ký tự và toàn số
            if (input.matches("\\d{12}")) {  
                cccd = input;
                break;
            } else {
                System.out.print(" CCCD không hợp lệ! Phải gồm đúng 12 số.\nNhập lại: ");
            }
        }
    }
    @Override
    public String toString(){
        return super.toString()+"cccd ="+cccd;
    }   
}
