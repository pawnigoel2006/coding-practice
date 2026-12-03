package Java;
import java.util.Scanner;
public class StudentMarksAnalyzer {
    public static void main(String[] args){
        System.out.println("Welcome to Student Marks Analyzer....");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name of the student:");
        String studentName = sc.nextLine();
        int[] marks = new int[5];
        System.out.println("Enter the marks of 5 subjects:");
        for(int i=0;i<5;i++){
            marks[i]=sc.nextInt();
        }
        System.out.println("Student Name: "+studentName);
        System.out.println("The marks are:");
        for(int i=0;i<5;i++){
            System.out.println("Subject "+(i+1)+": "+marks[i]);
        }
        int sum=0;
        for(int i=0;i<5;i++){
            sum+=marks[i];
        }
        System.out.println("Total marks:"+sum);
        double percentage=sum/5.0;
        System.out.println("Percentage:"+percentage);
        int highestMark=marks[0];
        int lowestMark=marks[0];
        for(int i=1;i<5;i++){
            if(marks[i]>highestMark){
                highestMark=marks[i];
            }
            if(marks[i]<lowestMark){
                lowestMark=marks[i];
            }
        }
        System.out.println("Highest Mark: "+highestMark);
        System.out.println("Lowest Mark: "+lowestMark);
        if(percentage>=90){
            System.out.println("Grade: A");
        }
        else if(percentage>=80){
            System.out.println("Grade: B");
        }
        else if(percentage>=70){
            System.out.println("Grade: C");
        }
        else if(percentage>=60){
            System.out.println("Grade: D");
        }
        else{
            System.out.println("Grade: F");
        }
        boolean isPass=true;
        for (int i=0;i<5;i++){
            if(marks[i]<33){
                isPass=false;
                break;
            }
        }
        if(isPass)
            System.out.println("Result:Pass");
        else
            System.out.println("Result:Fail");
        sc.close();
    }
}