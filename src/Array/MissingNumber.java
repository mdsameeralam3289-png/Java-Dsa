package Array;

import java.util.Scanner;

public class MissingNumber{
    public  static void main(String[]args){

        int[]arr = {1,2,3,5,6};

        int n = arr.length+1;
        int Totalsum = n*(n+1)/2;
        int sum =0;

        for(int i=0; i<arr.length; i++){
            sum = sum+arr[i];
        }
        int missing = Totalsum-sum;
        System.out.print("Missing is : "+ missing);
    }
}
