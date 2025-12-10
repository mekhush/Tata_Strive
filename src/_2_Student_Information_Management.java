class Stu {
    private int rollNumber;
    private String name;
    private int age;

    public int getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid age. Age must be positive.");
        }
    }

    public void StDetails() {
        System.out.println("Roll number = " + this.rollNumber);
        System.out.println("Name = " + this.name);
        System.out.println("Age = " + this.age);
    }
}

public class _2_Student_Information_Management {
    public static void main(String[] args) {
        Stu student1 = new Stu();

        //first input
        student1.setRollNumber(101);
        student1.setName("Alice");
        student1.setAge(20);

        //second input
//        student1.setRollNumber(102);
//        student1.setName("Alicia");
//        student1.setAge(-5);

        System.out.println("Roll number = " + student1.getRollNumber());
        System.out.println("Name = " + student1.getName());
        System.out.println("Age = " + student1.getAge());



    }
}
