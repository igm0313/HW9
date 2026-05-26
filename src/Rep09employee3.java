import java.util.Scanner;

public class Rep09employee3 {
    public static void main(String[] args){
        Employee []employ = new Employee[10];
        Scanner s = new Scanner(System.in);
        int num;
        String name,ssn;
        int salary;
        int sum=0;
        double average;

        System.out.print("How many employees? (max 10): ");
        num = Integer.parseInt(s.nextLine());
        System.out.println();

        for(int i =0; i<num; i++){
            System.out.println("Entering data for employee "+(i+1));
            System.out.print("Enter name: ");
            name = s.nextLine();
            while(true){
                try {
                    System.out.print("Enter SSN (no dashes or spaces): ");
                    ssn = s.nextLine();
                    if(ssn.length() == 8) break;
                    else{
                        throw new SSNLengthException("SSN Error: \'" + ssn + "\' is not 8 characters long.\n");
                    }
                } catch (SSNLengthException e) {
                    System.out.print(e.getMessage());
                    System.out.println("Please enter again.");
                }
            }
            while(true) {
                System.out.print("Enter salary: ");
                try {
                    salary = Integer.parseInt(s.nextLine());
                    break;
                }catch(NumberFormatException e){
                    System.out.println("Salary Error: A non-numeric value was entered.");
                    System.out.println("Please enter again.");
                }
            }
            sum += salary;
            employ[i] = new Employee(name,ssn,salary);
            System.out.println();
        }
        average = sum/(double)num;
        System.out.println();
        System.out.println("==== Employee List and Salary Evaluation ====");
        System.out.println();
        for(int i =0; i<num; i++){
            System.out.printf("Employee #%d\n",i+1);
            employ[i].output(average);
        }
    }
}
