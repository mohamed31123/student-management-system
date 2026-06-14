package model;

public class Student extends Person {

    private String departement;
    private double grade ;

    public Student(int id, String nom, int age, String departement, double grade) {
        super(id, nom, age);
        this.departement = departement;
        this.grade = grade;
    }

    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();

        System.out.println("ID" + getId() + "Nom" + getNom() + "Age" + getAge()
        + "Departement" + getDepartement() + "Grade" + getGrade());
    }
}
