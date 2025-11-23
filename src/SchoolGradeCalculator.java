import java.util.Scanner;

public class SchoolGradeCalculator {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter your name: ");
    String name = sc.nextLine();

    System.out.print("Enter number of subjects: ");
    int subjects = sc.nextInt();

    int[] marks = new int[subjects];
    int total = 0;

    for (int i = 0  ;i <  subjects ; i++) {
        System.out.print("Enter marks for subjects" +(i+1)+ ":");
        marks[i] = sc.nextInt();
        total += marks[i];
        }
        double average = (double) total/subjects;
        char grade;

        if (average >= 90) {
            grade ='A';
        }
        else if (average >= 80) {
            grade ='B';
        }
        else if (average >= 70) {
            grade ='C';
        }
        else {
            grade ='F';
        }
        System.out.println("😊RESULT SHEET");
        System.out.println("Student name:"+name);
        System.out.println("Total marks:"+total);
        System.out.println("Percentage average:"+average);
        System.out.println("Grade:"+grade);
        sc.close();

    }
}
