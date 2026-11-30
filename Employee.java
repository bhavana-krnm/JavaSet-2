class Employee{
    private int employeeId;
    private String employeeName;
    private double salary;
    Employee(int employeeId,String employeeName,double salary){
        this.employeeId=employeeId;
        this.employeeName=employeeName;
        this.salary=salary;
    }
    public int getEmployeeId(){
        return employeeId;
    }
    public void setEmployeeId(int employeeId){
        this.employeeId=employeeId;
    }
    public String getEmployeeName(){
        return employeeName;
    }
    public void setEmployeeName(String employeeName){
        this.employeeName=employeeName;
    }
    public double getSalary(){
        return salary;
    }
    public void setSalary(double salary){
        this.salary=salary;
    }
    void displayDetails(){
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Employee Name: "+employeeName);
        System.out.println("Salary: "+salary);
    }
    public static void main(String[] args){
        Employee e=new Employee(101,"Bhavana",50000);
        e.displayDetails();
    }
}