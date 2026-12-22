package BLDay4;


import java.util.Scanner;

public class TrainArrival {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter departure hour: ");
        int hour = sc.nextInt();

        System.out.print("Enter departure minute: ");
        int minute = sc.nextInt();

        System.out.print("Enter travel duration: ");
        int duration = sc.nextInt();

        // Convert into total minutes
        int total = (hour * 60) + minute + duration;

        // Calculate days ahead
        int days = total / 1440;

        // Remaining minutes
        int remaining = total % 1440;

        // Convert back to hours and minutes
        int arrivalHour = remaining / 60;
        int arrivalMinute = remaining % 60;

        System.out.println("Arrival Time:"+arrivalHour+":"+ arrivalMinute+"  "+ days);

    }
}
