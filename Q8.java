
class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculatePay());
    }
}

class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patients;

    Doctor(int id, String name, double salary,
           String specialization, double fee, int patients) {
        super(id, name, salary);
        this.specialization = specialization;
        consultationFee = fee;
        this.patients = patients;
    }

    double calculatePay() {
        return salary + consultationFee * patients;
    }
}

class Nurse extends Staff {
    String shift;
    int wardNumber;

    Nurse(int id, String name, double salary,
          String shift, int ward) {
        super(id, name, salary);
        this.shift = shift;
        wardNumber = ward;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("Night"))
            return salary + 3000;

        return salary;
    }
}

class Technician extends Staff {
    String labName;
    int certifications;

    Technician(int id, String name, double salary,
               String lab, int certifications) {
        super(id, name, salary);
        labName = lab;
        this.certifications = certifications;
    }

    double calculatePay() {
        return salary + certifications * 1000;
    }
}

public class Q8 {
    public static void main(String[] args) {
        Staff[] staff = {
            new Doctor(101, "Arun", 50000,
                       "Cardiology", 500, 20),

            new Nurse(102, "Priya", 30000,
                      "Night", 5),

            new Technician(103, "John", 25000,
                           "Blood Lab", 3)
        };

        for (Staff s : staff) {
            System.out.println("\nPayroll Report:");
            s.display();
        }
    }
}

