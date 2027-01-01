package services;

public class Employee {
    int id;
    String name;
    float salary;
    String city;

    public Employee(int id,String name,float salary,String city)
    {
        System.out.println("Employee Bean Created");
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.city = city;
    }

    @Override
    public String toString() {
        return "Employee[id = "+id + ",name = "+name + ",salary = " + salary + ",city = "+ city+"]";
    }

    public String employeeTask()
    {
        return "Every Employee acts productive but in reality they are less productive";
    }
}
