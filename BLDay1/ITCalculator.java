package BLDay1;
import java.util.*;
public class ITCalculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double salary=sc.nextDouble();
        double tax=0;

        if(salary>300000){
            tax+=0;
        }
        if(salary>300000){
            tax+=(Math.min(salary,700000)-300000)*0.05;
        }
        if(salary>700000){
            tax+=(Math.min(salary,1200000)-700000)*0.10;
        }
        if(salary>1200000){
            tax+=(salary-1200000)*0.15;
        }

        double cess=tax*0.04;
        double totaltax=tax+cess;
        double netTotal=salary-totaltax;
        System.out.println("Base Tax :"+tax);
        System.out.println("Cess :"+cess);
        System.out.println("Total Tax :"+totaltax);
        System.out.println("Take Home :"+netTotal);
    }
}
