package Assignment_lab;

abstract  class Employee {
    String employeeId;
    double salary ;

    public Employee(String employeeId, double salary){
        this.employeeId = employeeId;
        this.salary = salary;
    }

    abstract double calculateSalary();
}
