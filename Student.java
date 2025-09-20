package Grade_calculator;
import java.util.Scanner;
public class Student {
	    String name;
	    int[] marks;
	    int total;
	    double average;
	    char grade;
	    Student(String name, int subjects) {
	        this.name = name;
	        this.marks = new int[subjects];
	        this.total = 0;
	    }
	    void calculateResults() {
	        for (int mark : marks) {
	            total += mark;
	        }
	        average = (double) total / marks.length;

	        if (average >= 90) {
	            grade = 'A';
	        } else if (average >= 75) {
	            grade = 'B';
	        } else if (average >= 50) {
	            grade = 'C';
	        } else {
	            grade = 'F';
	        }
	    }

	    void displayResults() {
	        System.out.println("\n--- Student Report ---");
	        System.out.println("Name: " + name);
	        System.out.println("Total Marks: " + total);
	        System.out.println("Average: " + average);
	        System.out.println("Grade: " + grade);
	        System.out.println(grade == 'F' ? "Status: Fail ❌" : "Status: Pass ✅");
	    }
	}

	