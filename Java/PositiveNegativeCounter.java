
import java.util.Scanner;
public class PositiveNegativeCounter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of elements you want to input: ");
        int n=sc.nextInt();
        System.out.println("Enter the elements: ");
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int positiveCount=0,negativeCount=0,zeroCount=0;
        int[] positivenum=new int[n];
        int[] negativenum=new int[n];
        int[] zeronum=new int[n];
        for(int i=0;i<n;i++){
            if(arr[i]>0){
                positivenum[positiveCount]=arr[i];
                positiveCount++;
            }
            else if(arr[i]<0){
                negativenum[negativeCount]=arr[i];
                negativeCount++;
            }
            else{
                zeronum[zeroCount]=arr[i];
                zeroCount++;
            }
        }
        System.out.println("Positive numbers are: ");
        for(int i=0;i<positiveCount;i++){
            System.out.print(positivenum[i]+" ");
        }
        System.out.println("\nNegative numbers are: ");
        for(int i=0;i<negativeCount;i++){
            System.out.print(negativenum[i]+" ");
        }
        System.out.println("\nZero numbers are: ");
        for(int i=0;i<zeroCount;i++){
            System.out.print(zeronum[i]+" ");
        }
        System.out.println("\nCount of positive numbers: "+positiveCount);
        System.out.println("Count of negative numbers: "+negativeCount);
        System.out.println("Count of zero numbers: "+zeroCount);
        sc.close();
    }
}