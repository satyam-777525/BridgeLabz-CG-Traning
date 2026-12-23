package BLDay5;

public class SaddlePoint {
    public static void main(String[] args) {
        int arr[][] = {
                {3, 7, 8},
                {9, 11, 13},
                {15, 16, 17}
        };
        int n=arr.length;

        for(int i=0;i<n;i++){
            int min=arr[i][0];
            int col=0;
            for(int j=1;j<n;j++){
               if(arr[i][j]<min){
                   min=arr[i][j];
                   col=j;
               }
            }
            boolean ismax=true;
            for(int k=0;k<n;k++){
                if(min<arr[k][col]){
                    ismax=false;
                    break;
                }
            }
            if(ismax){
                System.out.println("SaddlePoint: "+min);
                System.out.println("Row: "+(i+1));
                System.out.println("Col: "+(col+1));
                break;
            }
        }
    }
}
