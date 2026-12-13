import java.util.Scanner;
public class ElementFrequencyCounter {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int size=sc.nextInt();
        System.out.println("Enter the elements of the array:");
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the element to find its frequency:");
        int element=sc.nextInt();
        int freq=0;
        for(int i=0;i<size;i++){
            if(arr[i]==element){
                freq++;
            }
        }
        System.out.println(element+" occurs "+freq+" times.");
        sc.close();
    }
}