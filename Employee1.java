class Employee1{
    int employeeId;
    String employeeName;
    double basicSalary;
    double calculateSalary(){
        return basicSalary;
    }
}
class Developer extends Employee1{
    @Override
    double calculateSalary(){
        return basicSalary+(basicSalary*0.10);
    }
    public static void main(String[] args){
        Developer d=new Developer();
        d.employeeId=1;
        d.employeeName="Bhanaa";
        d.basicSalary=678000;
        System.out.println("Employee ID: "+d.employeeId);
        System.out.println("Employee Name: "+d.employeeName);
        System.out.println("Final Salary: "+d.calculateSalary());
    }
}