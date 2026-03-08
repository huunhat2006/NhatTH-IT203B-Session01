class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
        super(msg);
    }
}

class UserB5 {
    private int age;

    public void setAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Tuoi > 0 Nhap lại: " + age);
        }
        this.age = age;
    }
    public int getAge() {
        return age;
    }
}

public class B5 {
    public static void main(String[] args) {
        UserB5 user = new UserB5();
        
        try {
            user.setAge(25);
            System.out.println("Tuoi duoc dat" + user.getAge());

            user.setAge(-5);
            System.out.println("Tuoi duoc dat" + user.getAge());
        } catch (InvalidAgeException e) {
            System.out.println("Loi: " + e.getMessage());
            System.out.println("loai: " + e.getClass().getSimpleName());
            
            System.out.println("\nLoi:");
            e.printStackTrace();
        }
        
        System.out.println("\nCT tiep tuc chay");
    }
}
