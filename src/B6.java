import java.util.Scanner;
import java.io.IOException;

class InvalidAgeExceptionB6 extends RuntimeException {
    public InvalidAgeExceptionB6(String msg) {
        super(msg);
    }
}
class FileProcessingExceptionB6 extends Exception {
    public FileProcessingExceptionB6(String msg) {
        super(msg);
    }
}

class UserB6 {
    private Integer age;
    private String name;
    public void setName(String name) {
        if (name ==null ||name.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten khong duoc de trong");
        }
        if (name.length() > 50) {
            throw new IllegalArgumentException("Ten khong duoc qua 50 ky tu");
        }
        this.name = name.trim();
    }
    public String getName() {
        return name;
    }
    public void setAge(int age) {
        if (age < 0 || age > 150) {
            throw new InvalidAgeExceptionB6("Tuoi phai tu 0 den 150. Nhap lai: " + age);
        }
        this.age = age;
    }
    public Integer getAge() {
        return age;
    }
    public void displayInfo() {
        if (name != null) {
            System.out.println("Ten: " + name);
        } else {
            System.out.println("Ten: Chua duoc thiet lap");
        }
        if (age != null) {
            System.out.println("Tuoi: " + age);
        } else {
            System.out.println("Tuoi: Chua duoc thiet lap");
        }
    }
}
class FileProcessorB6 {
    public void saveToFile(String data) throws FileProcessingExceptionB6 {
        try {
            if (data == null ||data.trim().isEmpty()) {
                throw new FileProcessingExceptionB6("Du lieu rong khong the luu");
            }
            if (data.contains("loi")) {
                throw new IOException("Khong the ghi vao file do loi he thong");
            }
            System.out.println("Luu file thanh cong: " +data);
        } catch (IOException e) {
            throw new FileProcessingExceptionB6("Loi xu ly file: " +e.getMessage());
        }
    }
    public void processUserData(String userData) throws FileProcessingExceptionB6 {
        System.out.println("Bat dau xu ly du lieu nguoi dung");
        if (userData ==null) {
            throw new FileProcessingExceptionB6("Du lieu nguoi dung null");
        }
        System.out.println("Du lieu can luu: " + userData);
        saveToFile(userData);
        System.out.println("Xu ly du lieu nguoi dung hoan tat");
    }
}
public class B6 {
    public static void main(String[] args) {
        demonstrateAgeCalculation();
        demonstrateGroupDivision();
        demonstrateUserManagement();
        demonstrateFileProcessing();
    }
    private static void demonstrateAgeCalculation() {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Nhap nam sinh: ");
            String input =scanner.nextLine();
            if (input == null|| input.trim().isEmpty()) {
                System.out.println("Vui long nhap nam sinh");
                return;
            }
            if (!input.matches("\\d+")) {
                System.out.println("Vui long nhap nam sinh bang so");
                return;
            }
            int namSinh =Integer.parseInt(input);
            int currentYear =java.time.Year.now().getValue();
            if (namSinh < 1900 || namSinh > currentYear) {
                System.out.println("Nam sinh khong hop le");
                return;
            }
            int tuoi =currentYear - namSinh;
            System.out.println("Tuoi cua ban la: " + tuoi);
        } catch (Exception e) {
            System.out.println("Da xay ra loi");
        } finally {
            scanner.close();
        }
    }
    private static void demonstrateGroupDivision() {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Nhap tong so nguoi dung:");
            int tong = Integer.parseInt(scanner.nextLine());
            System.out.println("Nhap so nhom:");
            int nhom = Integer.parseInt(scanner.nextLine());
            if (tong <= 0 ||nhom <= 0) {
                System.out.println("So nguoi va so nhom phai > 0");
                return;
            }
            if (nhom > tong) {
                System.out.println("So nhom khong the lon hon so nguoi");
                return;
            }
            int moiNhom =tong /nhom;
            int conLai =tong % nhom;
            System.out.println("Moi nhom co: " + moiNhom + " nguoi");
            if (conLai > 0) {
                System.out.println("Con lai: " + conLai + " nguoi");
            }
        } catch (Exception e) {
            System.out.println("Loi chia nhom");
        } finally {
            scanner.close();
        }
    }
    private static void demonstrateUserManagement() {
        UserB6 user =new UserB6();
        try {
            user.setName("NVA");
            user.setAge(25);
            user.displayInfo();
            try {
                user.setAge(-5);
            } catch(InvalidAgeExceptionB6 e) {
                System.out.println("Loi nghiep vu: " + e.getMessage());
            }
        } catch(Exception e) {
            System.out.println("Loi quan ly user");
        }
    }
    private static void demonstrateFileProcessing() {
        FileProcessorB6 processor =new FileProcessorB6();
        try {
            String data ="Ten: THN, Tuoi: 19";
            processor.processUserData(data);
            try {
                processor.processUserData("loi");
            } catch (FileProcessingExceptionB6 e) {
                System.out.println("Loi xu ly file: " + e.getMessage());
            }
        } catch (Exception e) {
            System.out.println("Loi xu ly file");
        }
    }
}