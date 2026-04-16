package Assignment_lab;

import java.io.PrintStream;

public class PayrollSystem {
    public static void main(String[]args){
        Subclass.FullTimeEmployee ft = new Subclass.FullTimeEmployee("FT-001" ,3000);
        Subclass.PartTimeEmployee pt = new Subclass.PartTimeEmployee("PT-002", -1000);
        System.out.println("----Payroll Processing----");
        System.out.println("Employee ID: " + ft.employeeId);
        System.out.println("Net salary (Full-Time) : $" + ft.calculateSalary());
        System.out.println("---------------------------------------------------");
        System.out.println("Employee ID: " + pt.employeeId);
        System.out.println("Net salary (Part-Time): $" + pt.calculateSalary() );
    }
}
