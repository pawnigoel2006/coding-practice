import java.util.Scanner;

public class PalindromeCheckRecursion {
    static int rev=0;
    public static int reverse_num(int n){
        if(n==0)
            return rev;
        int digit=n%10;
        rev=rev*10+digit;
        return reverse_num(n/10);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to check if it is a palindrome or not:");
        int n=sc.nextInt();
        int original=n;
        int rev=reverse_num(n);
        if(original==rev)
            System.out.println(original+" is a palindrome");
        else
            System.out.println(original+" is not a palindrome");
        sc.close();
    }
}