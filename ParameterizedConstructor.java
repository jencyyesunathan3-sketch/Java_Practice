
class Student {
    String name;
    int age;

    Student(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class ParameterizedConstructor {
    public static void main(String[] args) {
        Student s = new Student("John", 20);
        s.display();
    }
}

class Student {
    String name;
    int age;

    Student(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class ParameterizedConstructor {
    public static void main(String[] args) {
        Student s = new Student("John", 20);
        s.display();
    }
}
