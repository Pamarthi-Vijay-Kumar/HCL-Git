import java.util.*;
abstract class Employee{
    private int emp_id;
    private String emp_name;
    public void setName(String name){
        this.emp_name=name;
    }
    public void setId(int id){
        this.emp_id=id;
    }
    public String getName(){
        return this.emp_name;
    }
    public int getId(){
        return this.emp_id;
    }
    abstract int calculateSalary();
    public static void main(String[] args){
        Employee e=new FullTime("Dhanush",1,10000);
        Employee e2=new FullTime("Chaitanya",2,20000);
        
        Employee pe1=new PartTime("Vijay",1,5,10000);
        Employee pe2=new PartTime("Sandhya",2,6,20000);
        // Hii
        System.out.println("Full Time Emple Details");
        System.out.println("Employee Name  "+e.getName());
        System.out.println("Employee ID  "+e.getId());
        System.out.println("Employee Salary  "+e.calculateSalary());
        System.out.println("----------------------------");
        System.out.println("Full Time Emple Details");
        System.out.println("Employee Name  "+e2.getName());
        System.out.println("Employee ID "+e2.getId());
        System.out.println("Employee Salary "+e2.calculateSalary());
        System.out.println("----------------------------");
        System.out.println("Part Time Emple Details");
        System.out.println("Employee Name "+pe2.getName());
        System.out.println("Employee ID "+pe2.getId());
        System.out.println("Employee Salary "+pe2.calculateSalary());
        System.out.println("----------------------------");
        System.out.println("Part Time Emple Details");
        System.out.println("Employee Name "+pe1.getName());
        System.out.println("Employee ID "+pe1.getId());
        System.out.println("Employee Salary "+pe1.calculateSalary());
    }
}
class FullTime extends Employee{
     int salary;
    FullTime(String name,int id,int salary){
        this.setName(name);
        this.setId(id);
        this.salary=salary;
    }
    @Override 
    int calculateSalary(){
        return this.salary;
    }
}
class PartTime extends Employee{
    private int rate;
    private int hours;
    PartTime(String name,int id,int h,int r){
        this.setName(name);
        this.setId(id);
        this.rate=r;
        this.hours=h;
    }
    @Override 
    int calculateSalary(){
        return this.rate*this.hours;
    }
}

