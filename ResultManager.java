import java.util.Scanner;

class Learner {
    int id;
    String studentName;
    int sub1, sub2, sub3;
    double totalMarks, avg;
    String resultGrade;

    void getDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student ID: ");
        id = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter Student Name: ");
        studentName = sc.nextLine();
        System.out.print("Enter Marks for Subject 1: ");
        sub1 = sc.nextInt();
        System.out.print("Enter Marks for Subject 2: ");
        sub2 = sc.nextInt();
        System.out.print("Enter Marks for Subject 3: ");
        sub3 = sc.nextInt();
    }

    void computeResult() {
        totalMarks = sub1 + sub2 + sub3;
        avg = totalMarks / 3.0;

        if (avg >= 80)
            resultGrade = "A";
        else if (avg >= 65)
            resultGrade = "B";
        else if (avg >= 50)
            resultGrade = "C";
        else if (avg >= 33)
            resultGrade = "D";
        else
            resultGrade = "Fail";
    }

    void showDetails() {
        System.out.println("\n===== Student Report =====");
        System.out.println("Student ID : " + id);
        System.out.println("Name       : " + studentName);
        System.out.println("Marks      : " + sub1 + ", " + sub2 + ", " + sub3);
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Average(%) : " + avg);
        System.out.println("Grade      : " + resultGrade);
        System.out.println("===========================");
    }
}

public class ResultManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many students do you want to enter? ");
        int count = sc.nextInt();

        Learner[] list = new Learner[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\nEnter information for Student " + (i + 1) + ":");
            list[i] = new Learner();
            list[i].getDetails();
            list[i].computeResult();
        }

        System.out.println("\n========== Final Results ==========");
        for (int i = 0; i < count; i++) {
            list[i].showDetails();
        }

        System.out.println("\nAll student results displayed successfully!");
    }
}
