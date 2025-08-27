import java.io.*;
import java.math.*;
import java.security.*;
//import java.text.*;
import java.util.*;
//import java.util.concurrent.*;
//import java.util.regex.*;

public class MinimumSwap {

    // Complete the minimumSwaps function below.
    static int minimumSwaps(int[] arr) {
        int swapCount=0;
        int index = 0;
        while(index < arr.length)
        {
            int value = arr[index];
            //Current value in the right place...
            if (value == index + 1) {
                index++;
            } else { // else put current value in its right place
                int tempLeft = arr[index];
                arr[index] = arr[value-1];
                arr[value-1] = tempLeft;
                swapCount++;
            }
        }
            
        return swapCount;

    }

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws IOException {
    	
    	System.out.print("Enter number of lines here: ");

        int n = scanner.nextInt();
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        int[] arr = new int[n];

        System.out.print("Enter numbers here seperated by spaces: ");
        String[] arrItems = scanner.nextLine().split(" ");
        scanner.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");

        for (int i = 0; i < n; i++) {
        	//System.out.println("in the loop");
            int arrItem = Integer.parseInt(arrItems[i]);
            arr[i] = arrItem;
        }

        //System.out.println("about to run minSwaps");
        int res = minimumSwaps(arr);
        
        //System.out.println("about to print results");
        System.out.println(res);

        scanner.close();
    }
}
