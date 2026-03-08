import java.util.Scanner;

public class B2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Nhập tổng số người dùng: ");
            int tongSoNguoi = Integer.parseInt(scanner.nextLine());
            System.out.println("Nhập số lượng nhóm muốn chia: ");
            int soNhom = Integer.parseInt(scanner.nextLine());
            int soNguoiMoiNhom = tongSoNguoi / soNhom;
            System.out.println("Mỗi nhóm có: " + soNguoiMoiNhom + " người");
        } catch (NumberFormatException e) {
            System.out.println("Hay nhap so bang chu so ");
        } catch (ArithmeticException e) {
            System.out.println("Không thể chia cho 0!");
        } finally {
            scanner.close();
            System.out.println("Chương trình tiếp tục chạy các luồng lệnh phía sau");
        }
    }
}
