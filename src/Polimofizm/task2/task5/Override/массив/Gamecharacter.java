package Polimofizm.task2.task5.Override.массив;

public class Gamecharacter {
    protected String name;
    protected int health;

    public void attck(){
        System.out.println(name + "attack");
    }
    public void defend(){
        System.out.println(name + "defend");
    }
    public void getStatus(){
        System.out.println("----name   : " + name);
        System.out.println("----health :"+ health);
    }
}
