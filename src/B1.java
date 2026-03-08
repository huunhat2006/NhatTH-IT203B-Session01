import java.util.Scanner;

public class B1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Nhap năm sinh: ");
            String input = scanner.nextLine();

            int namSinh = Integer.parseInt(input);
            int tuoi = 2026 - namSinh;

            System.out.println("Tuoi cua ban la: " + tuoi);
        } catch (NumberFormatException e) {
            System.out.println("Hay nhap nam sinh bang so(vd: 2006)");
        } finally {
            scanner.close();
            System.out.println("Thuc hien don dep");
        }
    }
}