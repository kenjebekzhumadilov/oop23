package oop.Nur;

public class Programmer extends Employee{
    private String programmingLanguage;

    public Programmer(String name, int age, double salary, String programmingLanguage) {
        super(name, age, salary);
        this.programmingLanguage = programmingLanguage;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    public void setProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public void printinfo() {

        System.out.println("аты: "+ getName());
        System.out.println("Жашы: " + getAge());
        System.out.println("Айлыгы: "+ getSalary());
        System.out.println("тили: " + getProgrammingLanguage());
    }
}
