import java.util.Scanner;

public class StundentGrade {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter the number of students: ");
        int numberOfStudents = input.nextInt();

        
        int[] scores = new int[numberOfStudents];

        
        System.out.print("Enter " + numberOfStudents + " scores: ");

        for (int count = 0; count < scores.length; count++) {
            scores[i] = input.nextInt();
        }

        
        int best = scores[0];

        for (int count = 1; count < scores.length; count ++) {
            if (scores[count] > best) {
                best = scores[count];
            }
        }

        
        for (int count = 0; count < scores.length; count++) {

            char grade;

            if (scores[count] >= best - 10) {
                grade = 'A';
            }
            else if (scores[count] >= best - 20) {
                grade = 'B';
            }
            else if (scores[count] >= best - 30) {
                grade = 'C';
            }
            else if (scores[count] >= best - 40) {
                grade = 'D';
            }
            else {
                grade = 'F';
            }

            System.out.println()
                "Student " + count +
                " score is " + scores[count] +
                " and grade is " + grade;
            
        }
    }
}
