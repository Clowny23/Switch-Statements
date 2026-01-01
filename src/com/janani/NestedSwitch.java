package com.janani;
import java.util.Scanner;


/*public class NestedSwitch {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int empId=sc.nextInt();
        String dept=sc.next();
        switch(empId)
        {
            case 1:
                System.out.println("Janani Rajan");
                break;
            case 2:
                System.out.println("Rohit Sharma");
                break;
            case 3:
                System.out.println("Employee Number 3");
                switch(dept) {

                    case "AIDS":
                        System.out.println("AIDS dept");
                        break;
                    case "Management":
                        System.out.println("Management dept");
                        break;
                    default:
                        System.out.println("No dept available ");
                }
                break;
            default:
                System.out.println("Enter correct EmpId");

        }


    }
}*/


public class NestedSwitch {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int empId=sc.nextInt();
        String dept=sc.next();
        switch (empId) {
            case 1 -> System.out.println("Janani Rajan");
            case 2 -> System.out.println("Rohit Sharma");
            case 3 -> {
                System.out.println("Employee Number 3");
                switch (dept) {
                    case "AIDS" -> System.out.println("AIDS dept");
                    case "Management" -> System.out.println("Management dept");
                    default -> System.out.println("No dept available ");
                }
            }
            default -> System.out.println("Enter correct EmpId");
        }


    }
}
