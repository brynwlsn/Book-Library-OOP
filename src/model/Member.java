package src.model;

import src.observer.Observer;

public class Member implements Observer{
    //id member
    private int memberId;
    //nama member
    private String name;

    public Member(int memberId, String name){
        this.memberId = memberId;
        this.name = name;
    }

    //OBSERVER

    @Override
    public void update(String message) {//member menerima notifikasi
        System.out.println("[Notifikasi untuk " + name  + "] : " + message);
    }

    public int getMemberId() { //getter untuk id member
        return memberId;
    }

    public String getName() { //getter untuk nama member
        return name;
    }

}
