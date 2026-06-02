package oop.Nur;

public class Manager extends Employee{
    private int teamSize;

    public Manager(String name, int age, double salary, int teamSize) {
        super(name, age, salary);
        this.teamSize = teamSize;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }

    @Override
    public void printinfo() {
        System.out.println("Атф: "+getName());
        System.out.println("Жашы: "+ getAge());
        System.out.println("Айлыгы: "+ getSalary());
        System.out.println("Командадагы кызматкерлердин саны: "+ getTeamSize());
    }
}
