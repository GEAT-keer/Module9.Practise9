public abstract class OrganizationComponent {
    protected String name;

    public OrganizationComponent(String name) {
        this.name = name;
    }

    public void add(OrganizationComponent component) {}
    public void remove(OrganizationComponent component) {}

    public abstract void display(String indent);
    public abstract double getBudget();
    public abstract int getEmployeeCount();
    public OrganizationComponent find(String name) { return null; }
    public void listEmployees() {}
}