public class Employee extends OrganizationComponent {
    protected String position;
    protected double salary;

    public Employee(String name, String position, double salary) {
        super(name);
        this.position = position;
        this.salary = salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "Employee: " + name + " " + position + " " + salary);
    }

    @Override
    public double getBudget() {
        return salary;
    }

    @Override
    public int getEmployeeCount() {
        return 1;
    }

    @Override
    public OrganizationComponent find(String name) {
        if (this.name.equals(name)) return this;
        return null;
    }

    @Override
    public void listEmployees() {
        System.out.println(name);
    }
}