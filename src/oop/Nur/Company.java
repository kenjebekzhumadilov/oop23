package oop.Nur;

import java.util.Arrays;

public class Company {
    private String companyName;
    private Employee[] employees;
    private int count;

    public Company(String companyName, int size) {
        this.companyName = companyName;
        employees = new Employee[size];
    }

    public void addEmloyee(Employee employee) {
        if (count < employees.length) {
            employees[count] = employee;
            count++;
        } else {
            System.out.println("Массив толуп калды: ");
        }
    }

    public void printAllEmloyees() {
        System.out.println("\n+++++++++++ " + companyName + " +++++++++++++++ ");
        for (int i = 0; i < count; i++) {
            employees[i].printinfo();
            System.out.println();
        }
    }

    public double calculateTotalSalary() {
        double total = 0;
        for (int i = 0; i < count; i++) {
            total += employees[i].getSalary();
        }
        return total;
    }

}
