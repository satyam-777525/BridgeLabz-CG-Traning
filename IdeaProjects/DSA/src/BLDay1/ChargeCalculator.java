package BLDay1;
import java.util.*;
public class ChargeCalculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        char zone=sc.next().charAt(0);
        double w=sc.nextDouble();
        boolean hazardous=sc.nextBoolean();
        boolean priority=sc.nextBoolean();

        double rate=0;
        if(zone=='N'){
            rate=12;
        }
        else if(zone=='S'){
            rate=15;
        }
        else if(zone=='E'){
            rate=18;
        }
        else if(zone=='W'){
            rate=14;
        }
        double charge=w*rate;

        double heavy=0;
        if(w>50){
            heavy=charge*0.10;
        }
        double total=0;
        double haza=0;
        if(hazardous){
            haza=500;
        }
        total+=charge+heavy+haza;

        if(priority){
            total=total*1.25;
        }
        System.out.println("Zone Base Charge :"+charge);
        System.out.println("Heavy Fee (10%) :"+heavy);
        System.out.println("Hazard Escort Fee :"+haza);
        System.out.println("Priority Total :"+total);
    }
}
