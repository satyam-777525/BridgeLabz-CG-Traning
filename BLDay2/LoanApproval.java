package capegemini.BLDay2;

import java.util.*;

public class LoanApproval {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int creditScore=sc.nextInt();
        double income=sc.nextDouble();
        double debt=sc.nextDouble();

        if(creditScore<600){
            System.out.println("Loan Decision: Rejected");
        }
        else if(creditScore>=750 && debt<=40) {
            System.out.println("Loan Decision: Approved(Prime 9%)");
        }
        else if(creditScore>=600 && creditScore<=749&& debt<=35&& income>=400000){
            System.out.println("Loan Decision: Approved (Standard 11.5%)");
        }
        else{
            System.out.println("Loan Decision: Manual Review");
        }
    }
}
