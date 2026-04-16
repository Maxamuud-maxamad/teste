package Assignment_lab;

public class Subclass {

    static class FullTimeEmployee extends Employee implements Taxable, BonusEligible{

        public FullTimeEmployee(String id , double salary){
            super( id, salary);
        }

        @Override
        double calculateSalary() {
            return salary + calculateBonus() - calculateTax();
        }

        @Override
        public double calculateTax(){
            return  salary * 0.15 ;
        }

        @Override
        public double calculateBonus() {
            return salary * 0.05;

        }
    }
    static class PartTimeEmployee extends Employee implements  Taxable {

        public PartTimeEmployee(String id , double salary){
            super(id,salary);
        }

        @Override
        double calculateSalary() {
            return salary - calculateTax();
        }

        @Override
        public double calculateTax() {
            return salary * 0.05;
        }
    }
}
