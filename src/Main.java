import java.util.HashMap;
import java.util.Scanner;


public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);

        /* ------------------------------------- Challenge 1
        Write a program that declares 1 integer variable x, and then assigns 7 to it. Write an if statement to print
        out “Less than 10” if x is less than 10. Change x to equal 15, and notice the result
        (console should not display anything).
         */
//        int x = 7;
//        x = 15;
//
//        if(x < 10){
//            System.out.println("Less than 10");
//        }

        /* ------------------------------------- Challenge 2
        Write a program that declares 1 integer variable x, and then assigns 7 to it. Write an if-else statement that
        prints out “Less than 10” if x is less than 10, and “Greater than 10” if x is greater than 10. Change x to 15
        and notice the result.
        */

//            int x = 7;
//            x = 15;
//            if(x < 10){
//                System.out.println("Less than 10");
//            }else{
//                System.out.println("Greater than 10");
//            }

        /* ------------------------------------- Challenge 3
        Write a program that declares 1 integer variable x, and then assigns 15 to it. Write an if-else-if statement
        that prints out “Less than 10” if x is less than 10; “Between 10 and 20” if x is greater than 10 but less than
        20, and “Greater than or equal to 20” if x is greater than or equal to 20. Change x to 50 and notice the result.
         */
//            int x = 15;
//            x = 50;
//            if(x < 10){
//                System.out.println("Less than 10");
//            } else if (x > 10 && x < 20) {
//                System.out.println("Between 10 and 20");
//            }else if (x >= 20) {
//                System.out.println("Greater than or equal to 20");
//            }

        /* ------------------------------------- Challenge 4
        Write a program that declares 1 integer variable x, and then assigns 15 to it. Write an if-else statement
        that prints “Out of range” if the number is less than 10 or greater than 20 and prints “In range” if the
        number is between 10 and 20 (including equal to 10 or 20). Change x to 5 and notice the result.
         */
//        int x = 15;
//        x = 5;
//        if(x < 10 | x > 20){
//            System.out.println("Out of range.");
//        }
//        else if(x >= 10 && x <= 20){
//            System.out.println("In range.");
//        }

        /* ------------------------------------- Challenge 5
        Write a program that uses if-else-if statements to print out grades A, B, C, D, F, according to the
        following criteria:
        A: 90-100
        B: 80-89
        C: 70-79
        D: 60-69
        F: <60
        Use the Scanner class to accept a number score from the user to determine the letter grade. Print out
        “Score out of range” if the score is less than 0 or greater than 100.
         */
//        System.out.println("Enter score: ");
//        int grade = sc.nextInt();
//
//        if(grade >= 90 | grade <= 100) {
//            System.out.println('A');
//        }
//        else if (grade >= 80 | grade <= 89) {
//            System.out.println('B');
//        }
//        else if (grade >=70 | grade <= 79) {
//            System.out.println('B');
//        }
//        else if (grade >= 60 | grade <= 69) {
//            System.out.println('B');
//        }
//        else {
//            System.out.println("F");
//        }
        /* ------------------------------------- Challenge 6
        Write a program that accepts an integer between 1 and 7 from the user. Use a switch statement to print out the
        corresponding weekday. Print “Out of range” if the number is less than 1 or greater than 7. Do not forget to
        include “break” statements in each of your cases.
         */

//        boolean valid = true;
//
//        while (valid) {
//            System.out.println("Enter day of week by number: ");
//            int userInput = sc.nextInt();
//
//            switch (userInput) {
//                case 1:
//                    System.out.println("Monday");
//                    valid = false;
//                    break;
//                case 2:
//                    System.out.println("Tuesday");
//                    valid = false;
//                    break;
//                case 3:
//                    System.out.println("Wednesday");
//                    valid = false;
//                    break;
//                case 4:
//                    System.out.println("Thursday");
//                    valid = false;
//                    break;
//                case 5:
//                    System.out.println("Friday");
//                    valid = false;
//                    break;
//                case 6:
//                    System.out.println("Saturday");
//                    valid = false;
//                    break;
//                case 7:
//                    System.out.println("Sunday");
//                    valid = false;
//                    break;
//                default:
//                    System.out.println("Invalid input, Enter number 1-7");
//            }
//        }
        /* ------------------------------------- Challenge 7
        Create a program that lets the users input their filing status and income. Display how much tax the user would
        have to pay according to status and income. The U.S. federal personal income tax is calculated based on the
        filing status and taxable income. There are four filing statuses: Single, Married Filing Jointly, Married Filing
        Separately, and Head of Household. The tax rates for 2009 are shown below.
         */
        HashMap<String, String> fillingTypes = new HashMap<String, String>() {{
            put("1", "Single");
            put("2", "Married Filling Jointly");
            put("3", "Married Filling Separately");
            put("4", "Head of Household");
        }};

        System.out.println("Enter number for filling type.");
        fillingTypes.forEach((key, value) -> {
            System.out.printf("     %s: %s\n", key, value);
        });

        String fillingStatus = sc.nextLine();
        System.out.printf("You're filling: %s\n", fillingTypes.get(fillingStatus));

        System.out.println("Now Enter your income: ");
        int income = sc.nextInt();


        switch (fillingTypes.get(fillingStatus)) {
            case "Single":
                if (income >= 0 && income <= 8350) {
                    System.out.println("10%");
                } else if (income >= 8351 && income <= 33950) {
                    System.out.println("15%");
                } else if (income >= 33951 && income <= 82250) {
                    System.out.println("25%");
                } else if (income >= 82251 && income <= 171550) {
                    System.out.println("28%");
                } else if (income >= 171551 && income <= 372950) {
                    System.out.println("33%");
                } else if (income >= 372951) {
                    System.out.println("35%");
                }
                break;
            case "Married Filling Jointly":
                if (income >= 0 && income <= 16700) {
                    System.out.println("10%");
                } else if (income >= 16701 && income <= 67900) {
                    System.out.println("15%");
                } else if (income >= 67901 && income <= 137050) {
                    System.out.println("25%");
                } else if (income >= 137051 && income <= 208850) {
                    System.out.println("28%");
                } else if (income >= 208851 && income <= 372950) {
                    System.out.println("33%");
                } else if (income >= 372951) {
                    System.out.println("35%");
                }
                break;

            case "Married Filling Separately":
                if (income >= 0 && income <= 8350) {
                    System.out.println("10%");
                } else if (income >= 8351 && income <= 33950) {
                    System.out.println("15%");
                } else if (income >= 33951 && income <= 68525) {
                    System.out.println("25%");
                } else if (income >= 68526 && income <= 104425) {
                    System.out.println("28%");
                } else if (income >= 104426 && income <= 186475) {
                    System.out.println("33%");
                } else if (income >= 186476) {
                    System.out.println("35%");
                }
                break;

            case "Head of Household":
                if (income >= 0 && income <= 11950) {
                    System.out.println("10%");
                } else if (income >= 11951 && income <= 45500) {
                    System.out.println("15%");
                } else if (income >= 45501 && income <= 117450) {
                    System.out.println("25%");
                } else if (income >= 117451 && income <= 190200) {
                    System.out.println("28%");
                } else if (income >= 190201 && income <= 372950) {
                    System.out.println("33%");
                } else if (income >= 372951) {
                    System.out.println("35%");
                }
                break;
            default:
                break;
        }
        sc.close();
    }
}
