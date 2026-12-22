
class Institution {
    Institution() {
        System.out.println("Institution created");
    }

    void cleanup() {
        System.out.println("Institution cleaned");
    }
}

class College extends Institution {
    College() {
        System.out.println("College created");
    }

    void cleanup() {
        System.out.println("College cleaned");
        super.cleanup();
    }
}

class Department extends College {
    Department() {
        System.out.println("Department created");
    }

    void cleanup() {
        System.out.println("Department cleaned");
        super.cleanup();
    }
}

public class Q6 {
    public static void main(String[] args) {
        Department d = new Department();

        System.out.println("\nCleanup:");
        d.cleanup();

        d = null;
    }
}

/*
Build order:
Institution -> College -> Department

Cleanup order:
Department -> College -> Institution

Cleanup is performed in reverse order because
the child depends on the parent, so the child
should be cleaned before its parent.

Java does not guarantee automatic destructor calls.
This example uses an explicit cleanup() method.
*/
