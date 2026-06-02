import Polimofizm.task2.Practic.*;
import Polimofizm.task2.Practic.Dog;
import Polimofizm.task2.task5.Notifier;
import oop.Nur.Company;
import oop.Nur.Employee;
import oop.Nur.Manager;
import oop.Nur.Programmer;

void main(String[] args) {
    Company company = new Company("IT Academy",12);
    Programmer pro =
            new Programmer("Kenje",26,1000,"Java");
    Programmer pro2 =
            new Programmer("Jodar",20,2000,"Java22");
    Manager manager =
            new Manager("Kutya",23,20.000d,12);

    company.addEmloyee(pro);
    company.addEmloyee(pro2);
    company.addEmloyee(manager);

    System.out.println("Баштапкы маалымат: ");
    company.printAllEmloyees();

    pro2.increaseSalary(10000);


    System.out.println("Айлык кобойгондон кийин: ");
    pro2.printinfo();

    System.out.println();

    System.out.println("Жалпы айлык фонду: "
            + company.calculateTotalSalary());


}
