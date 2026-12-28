
class Student {

    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    Student(int rollNo, String name) {
        this(rollNo, name, "General", 50000.0);
    }

    Student(int rollNo, String name, String course) {
        this(rollNo, name, course, 50000.0);
    }

    Student(int rollNo, String name, String course, double fees) {
        this(rollNo, name, course, fees,
                name.toLowerCase().replace(" ", "") + "@gmail.com");
    }

    Student(int rollNo, String name, String course,
            double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    Student(Student s) {
        this(s.rollNo, s.name, s.course, s.fees, s.email);
    }

    void display() {
        System.out.println(rollNo + " " + name + " " +
                course + " " + fees + " " + email);
    }

    public static void main(String[] args) {

        Student s1 = new Student(1, "Arun");
        Student s2 = new Student(2, "Bala", "CSE");
        Student s3 = new Student(3, "David", "IT", 60000);
        Student s4 = new Student(4, "John", "ECE", 55000,
                "john@gmail.com");

        Student s5 = new Student(s4);

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        s4.name = "Changed Name";

        System.out.println("After modifying original:");
        s4.display();
        s5.display();
    }
}
