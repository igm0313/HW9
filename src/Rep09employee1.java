import java.util.Scanner;

public class Rep09employee1 {
    public static void main(String[] args){
        Employee []employ = new Employee[10];
        Scanner s = new Scanner(System.in);
        int num;
        String name,ssn;
        int salary;

        System.out.print("How many employees? (max 10): ");
        num = Integer.parseInt(s.nextLine());
        System.out.println();

        for(int i =0; i<num; i++){
            System.out.println("Entering data for employee "+(i+1));
            System.out.print("Enter name: ");
            name = s.nextLine();
            System.out.print("Enter SSN (no dashes or spaces): ");
            ssn = s.nextLine();
            System.out.print("Enter salary: ");
            salary = Integer.parseInt(s.nextLine());
            employ[i] = new Employee(name,ssn,salary);
        }
    }
}
