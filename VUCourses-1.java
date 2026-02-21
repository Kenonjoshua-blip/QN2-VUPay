/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;

public class VUCourses {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String moduleCode;
        String courseName = "";
        int tuition = 0;

        System.out.println("===== VUPay Course Lookup System =====");
        System.out.print("Enter Module Code: ");
        moduleCode = input.nextLine().toUpperCase();

        switch(moduleCode)
        {
            case "BSF":
                courseName = "BSc. Software Engineering";
                tuition = 900000;
                break;

            case "BIT":
                courseName = "BSc. Information Technology";
                tuition = 750000;
                break;

            case "BCS":
                courseName = "BSc. Computer Science";
                tuition = 800000;
                break;

            case "BCE":
                courseName = "BSc. Computer Engineering";
                tuition = 950000;
                break;

            default:
                System.out.println("Wrong Module Code details");
                return;
        }

        System.out.println("\nCourse Details");
        System.out.println("Course Name: " + courseName);
        System.out.println("Tuition Fee: " + tuition + " UGX");
    }
}
