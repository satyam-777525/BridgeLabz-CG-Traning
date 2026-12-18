package BLDay1;
import java.util.*;
public class clockAngle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String time=sc.next();
        String str[]=time.split(":");
        int hour=Integer.parseInt(str[0]);
        int min=Integer.parseInt(str[1]);

        double minangle=min*6;
        double hourangle=(hour%12)*30+min*0.5;

        double angle=Math.abs(hourangle-minangle);
        if(angle>180){
            angle=360-angle;
        }
        System.out.println("Smaller Hand Angle :"+angle);
    }
}
