import java.util.Scanner;
import java.io.FileNotFoundException;

class InvalidAgeExceptionB7 extends Exception {
    public InvalidAgeExceptionB7(String message) {
        super(message);
    }
}
class InvalidEmailExceptionB7 extends Exception {
    public InvalidEmailExceptionB7(String message) {
        super(message);
    }
}
public class B7_BTTH {
    public static String registerUser(String name, String ageInput, String email)
            throws InvalidAgeExceptionB7,InvalidEmailExceptionB7 {
        int age;
        try {
            age =Integer.parseInt(ageInput);
        } catch (NumberFormatException e) {
            throw e;
        }
        if (age < 18) {
            throw new InvalidAgeExceptionB7("Loi nghiep vu:Tuoi khong du de dang ky he thong.");
        }
        if (email ==null||!email.contains("@")) {
            throw new InvalidEmailExceptionB7("Loi nghiep vu:Email khong hop le.");
        }
        return "Ten:" + name + ", Tuoi:" + age + ", Email:" + email;
    }
    public static void saveUserToFile(String userData)throws FileNotFoundException {
        if (userData ==null) {
            throw new FileNotFoundException("Khong tim thay file luu tru.");
        }
        System.out.println("Dang luu du lieu nguoi dung...");
        System.out.println("Du lieu:" + userData);
        System.out.println("Luu thanh cong.");
    }
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        try {
            System.out.println("Nhap ten:");
            String name=scanner.nextLine();
            System.out.println("Nhap tuoi:");
            String ageInput= scanner.nextLine();
            System.out.println("Nhap email:");
            String email = scanner.nextLine();
            String userData =registerUser(name, ageInput, email);
            System.out.println("Dang ky thanh cong!");
            saveUserToFile(userData);
        }
        catch (InvalidAgeExceptionB7 e) {
            System.out.println(e.getMessage());
        }
        catch (InvalidEmailExceptionB7 e) {
            System.out.println(e.getMessage());
        }
        catch (NumberFormatException e) {
            System.out.println("Tuoi phai la mot con so!");
        }
        catch (FileNotFoundException e) {
            System.out.println("Loi he thong: " + e.getMessage());
        }
        finally {
            System.out.println("Hoan tat luong xu ly dang ky.");
            scanner.close();
        }
    }
}