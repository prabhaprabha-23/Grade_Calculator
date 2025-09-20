package Grade_calculator;

import java.util.Scanner;

public class StudentGradeCalculator {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Student Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter number of subjects: ");
	        int subjects = sc.nextInt();

	        Student student = new Student(name, subjects);

	        for (int i = 0; i < subjects; i++) {
	            System.out.print("Enter marks for Subject " + (i + 1) + ": ");
	            student.marks[i] = sc.nextInt();
	        }

	        student.calculateResults();
	        student.displayResults();

	        sc.close();
	    }
	

}


