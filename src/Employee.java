public class Employee extends Person{
    String ssn;
    int salary;

    Employee(){
        ssn = "22300618";
        salary = 0;
        super();
    }

    Employee(String name,String ssn, int salary){
        super.name = name;
        this.ssn = ssn;
        this.salary = salary;
    }

    public void output(double average){
        System.out.println("Name: " +name);
        System.out.println("SSN: " +ssn);
        System.out.println("Salary: " +salary);
        if(salary>average)
            System.out.println("Salary: Above Average");
        else if(salary<average)
            System.out.println("Salary: Below Average");
        else
            System.out.println("Salary: The same as Average");
        System.out.println();
    }
}
