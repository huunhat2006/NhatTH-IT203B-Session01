import java.io.IOException;

public class B4 {

    public void saveToFile(String data) throws IOException {
        System.out.println("MethodC:ghi file...");
        throw new IOException("Khong the ghi vao file");
    }

    public void processUserData(String userData) throws IOException {
        System.out.println("MethodB:Xu ly du lieu...");
        System.out.println("MethodB:Du lieu can lưu: " + userData);
        saveToFile(userData);
        System.out.println("Method B:Xu ly du lieu xong");
    }
    public static void main(String[] args) {
        B4 demo = new B4();
        String userData = "Tên: THN, Tuổi: 19";
        System.out.println("MethodA:Luu du lieu nguoi dung");
        try {
            demo.processUserData(userData);
            System.out.println("MethodA:Luu thanh cong");
            
        } catch (IOException e) {
            System.out.println("MethodA:Da phat hien loi");
            System.out.println("MethodA:Loi: " + e.getMessage());
            System.out.println("MethodA:CT van chạy");
        }
    }
}
