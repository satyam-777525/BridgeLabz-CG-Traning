package capegemini.BLDay2;

import java.util.Scanner;

public class HotelRoom {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        char room=sc.next().charAt(0);
        int night=sc.nextInt();
        boolean peak=sc.nextBoolean();
        boolean weekend=sc.nextBoolean();
        boolean breakfast=sc.nextBoolean();

        double rate=0;
        if(room=='S'){
            rate=2500;
        }
        if(room=='D'){
            rate=4000;
        }
        if(room=='U'){
            rate=7000;
        }
        if(peak){
            rate=rate+(rate*25/100);
        }
        if(weekend){
            rate+=500;
        }
        if(breakfast){
            rate+=350;
        }
        double total=rate*night;
        System.out.println("night rate :"+rate);
        System.out.println("total charge :"+total);
    }
}
