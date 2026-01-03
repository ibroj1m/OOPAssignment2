package models;

public class Student extends Person {

    private double gpa;


    public Student() {
        super();
    }

    @Override
    public String getPosition() {
        return "";
    }


    public Student(String name, String surname, double gpa) {
        super(name, surname);
        this.gpa = gpa;
    }


    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }


    @Override
    public double getPaymentAmount() {
        if (gpa > 2.67) {
            return 52372.00;
        }
        return 0.00;
    }


    @Override
    public String toString() {
        return "Student: " + super.toString();
    }
}