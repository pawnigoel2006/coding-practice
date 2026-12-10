import java.util.Scanner;
public class VowelConsonantCounter {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String str=sc.nextLine();
        int vowelCount=0,constCount=0,digCount=0,spaceCount=0;
        for(int i=0;i<str.length();i++){
            char ch=Character.toLowerCase(str.charAt(i));
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
                vowelCount++;
            else if(ch>='a'&&ch<='z')
                constCount++;
            else if(ch>='0'&&ch<='9')
                digCount++;
            else if(ch==' ')
                spaceCount++;
        }
        System.out.println("Vowels: " + vowelCount);
        System.out.println("Consonants: " + constCount);
        System.out.println("Digits: " + digCount);
        System.out.println("Spaces: " + spaceCount);
        sc.close();
    }
}