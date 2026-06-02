package Polimofizm.task2.task5;

import java.util.Arrays;

public class Notifier {

    public Notifier() {

    }

    public void send (String message){
        System.out.println("жалпы:" + message);
    }
    public void send (String to, String message){
        System.out.println("-> :" + to + "билдируу" + message);
    }
    public void send (String to, String type, String message){
        String text = switch (type){
            case "email" -> "EMAIL";
            case "sms" -> "SMS";
            case "push" -> "PUSH" ;
            default -> "NOTIFICATION";
        };
        System.out.println("-> :" + to + "[" + text + "]" + "билдируу"+ message);
    }
    public void send(String[] users, String message){
        System.out.println("массалык билдируу :");
        for (String user : users ){
            System.out.println("->" + user + ":" + message);
        }
    }
//    Notifier notifier = new Notifier();
//    notifier.send("Java 23");
//    notifier.send(" Kenje "," Hello ");
//    notifier.send(" Kutbidin ","push"," Hello ");
//    notifier.send(new String[]{" Kenjebek, Jodar, Askat, Sayan, Baitik, Albina, Nurayim "},"School Java");
//}
}
