package Polimofizm.task2.Practic;

public class Cat extends Animal{


    public Cat(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                '}';
    }

    @Override
    public void voice() {
        System.out.println("мяу");
    }

    @Override
    public void move() {
        System.out.println("4 ног");
    }

}
