import java.util.Scanner;
public class SecondLargestElement {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the elements of array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int largest=arr[0];
        int second_larg = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(arr[i]>largest){
                second_larg=largest;
                largest=arr[i];
            }
            else if(arr[i] > second_larg && arr[i] < largest) {
                second_larg = arr[i];
            }
        }
        if(second_larg == Integer.MIN_VALUE)
            System.out.println("No distinct second largest element");
        else
            System.out.println("The second largest element is: " + second_larg);
        sc.close();
    }
}