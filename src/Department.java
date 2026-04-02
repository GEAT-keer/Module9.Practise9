import java.util.ArrayList;
import java.util.List;

public class Department extends OrganizationComponent {
    private List<OrganizationComponent> components = new ArrayList<>();

    public Department(String name) {
        super(name);
    }

    @Override
    public void add(OrganizationComponent component) {
        if (!components.contains(component)) {
            components.add(component);
        }
    }

    @Override
    public void remove(OrganizationComponent component) {
        if (components.contains(component)) {
            components.remove(component);
        }
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "Department: " + name);
        for (OrganizationComponent c : components) {
            c.display(indent + "  ");
        }
    }

    @Override
    public double getBudget() {
        double total = 0;
        for (OrganizationComponent c : components) {
            total += c.getBudget();
        }
        return total;
    }

    @Override
    public int getEmployeeCount() {
        int total = 0;
        for (OrganizationComponent c : components) {
            total += c.getEmployeeCount();
        }
        return total;
    }

    @Override
    public OrganizationComponent find(String name) {
        if (this.name.equals(name)) return this;
        for (OrganizationComponent c : components) {
            OrganizationComponent result = c.find(name);
            if (result != null) return result;
        }
        return null;
    }

    @Override
    public void listEmployees() {
        for (OrganizationComponent c : components) {
            c.listEmployees();
        }
    }
}
