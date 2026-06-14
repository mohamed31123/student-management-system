package model;

public class GraduatedStudent extends Student {
    private String thisIsTitile;

    public GraduatedStudent(int id, String nom, int age, String departement, double grade, String thisIsTitile) {
        super(id, nom, age, departement, grade);
        this.thisIsTitile = thisIsTitile;
    }

    public String getThisIsTitile() {
        return thisIsTitile;
    }

    public void setThisIsTitile(String thisIsTitile) {
        this.thisIsTitile = thisIsTitile;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("this is titile" + thisIsTitile);
    }
}
