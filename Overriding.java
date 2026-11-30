class Student {

    int studentId;
    String studentName;

    Student(int id, String name) {
        studentId = id;
        studentName = name;
    }

    void displayDetails() {
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + studentName);
    }
}

class ScholarshipStudent extends Student {

    double scholarshipAmount;

    ScholarshipStudent(int id, String name, double amount) {

        super(id, name);

        scholarshipAmount = amount;
    }

    @Override
    void displayDetails() {

        super.displayDetails();

        System.out.println("Scholarship: " + scholarshipAmount);
    }
}

public class Overriding{

    public static void main(String[] args) {

        ScholarshipStudent s =
            new ScholarshipStudent(101, "Teju", 10000);

        s.displayDetails();
    }
}