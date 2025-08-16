import java.io.*;
import java.util.*;

 class number {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 5};
        int n = arr.length + 1;

     
        int expectedSum = n * (n + 1) / 2;

       
        int Sum = 0;
        for (int num : arr) {
            Sum += num;
        }

    
        int number = expectedSum - Sum;

        System.out.println("Missing number is: " + number);
    }
}
