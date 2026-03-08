class User {
    private int age;

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Tuoi > 0!");
        }
        this.age =age;
    }
    public int getAge() {
        return age;
    }
}

public class B3 {
    public static void main(String[] args) {
        User user =new User();
        try {
            user.setAge(25);
            System.out.println("Tuoi duoc dat" + user.getAge());

            user.setAge(-5);
            System.out.println("Tuoi duoc dat" + user.getAge());

        } catch (IllegalArgumentException e) {
            System.out.println("Loi: " + e.getMessage());
        }
        System.out.println("CT tiep tuc chay");
    }
}
