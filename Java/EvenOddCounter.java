package Java;
import java.util.Scanner;

public class EvenOddCounter {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int evenCount=0;
        int oddCount=0;
        int even[] = new int[n];
        int odd[] = new int[n];
        for(int i=0;i<n;i++){
            if(arr[i]%2==0){
                even[evenCount] = arr[i];
                evenCount++;
            } else{
                odd[oddCount] = arr[i];
                oddCount++;
            }
        }
        System.out.println("Even numbers are:");
        for(int i=0;i<evenCount;i++){
            System.out.print(even[i]+" ");
        }
        System.out.println();
        System.out.println("Odd numbers are:");
        for(int i=0;i<oddCount;i++){
            System.out.print(odd[i]+" ");
        }
        System.out.println();
        System.out.println("Total even numbers:"+evenCount);
        System.out.println("Total odd numbers:"+oddCount);
        sc.close();
    }
}
