package fig3;

import java.util.List;

public abstract class Company {
    public void createSoftware() {
        List<Employee> employees = getEmployees();
        for (Employee employee : employees) {
            employee.doWork();
        }
    }

    public abstract List<Employee> getEmployees();
}