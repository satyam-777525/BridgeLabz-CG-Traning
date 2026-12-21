package BLDay3;

import java.util.*;

public class WaterSupplyBill{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Water Usage: ");
        double usage =sc.nextDouble();

        double charge =0;
        double rebate =0;
        double levy =0;

        if (usage<=20) {
            charge =usage*15;
        }else if(usage<=50) {
            charge =(20*15)+(usage-20)*28;
        } else {
            charge=(20*15)+(30*28)+(usage-50)*42;
        }

        if(usage<15){
            rebate = 100;
        }

        if(usage>60){
            levy=charge*0.12;
        }

        double total=charge-rebate+levy;

        System.out.println("Usage Charge : "+ charge);
        System.out.println("Levy : "+ levy);
        System.out.println("Total :"+ total);

    }
}
