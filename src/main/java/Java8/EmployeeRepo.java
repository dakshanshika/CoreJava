package Java8;

import java.util.Arrays;
import java.util.List;

public class EmployeeRepo {

    public List<Employee> employeeList(){

        Project p1 = new Project("P001", "Alpha", "ABC Corp", "Alice");
        Project p2 = new Project("P002", "Beta", "XYZ Ltd", "Bob");
        Project p3 = new Project("P003", "Gamma", "ABC Corp", "Alice");
        Project p4 = new Project("P004", "Delta", "TechWorld", "Charlie");
        Project p5 = new Project("P005", "Epsilon", "MoneyMatters", "Daniel");
        Project p6 = new Project("P006", "Zeta", "SmartTech", "Eva");
        Project p7 = new Project("P007", "Eta", "BrandBoost", "George");
        Project p8 = new Project("P008", "Theta", "InnoSoft", "Hannah");
        Project p9 = new Project("P009", "Iota", "FastTrack", "Ian");
        Project p10 = new Project("P010", "Kappa", "DigitalWave", "Jessica");

        List<Employee> employeeList =List.of(
        new Employee(1, "John Doe", "Development", Arrays.asList(p1, p2), 80000, "Male"),
        new Employee(2, "Jane Smith", "Development", Arrays.asList(p3), 80000, "Female"),
        new Employee(3, "Robert Brown", "Sales", Arrays.asList(p4), 60000, "Male"),
        new Employee(4, "Lisa White", "HR", Arrays.asList(p1), 55000, "Female"),
        new Employee(5, "Michael Green", "Finance", Arrays.asList(p5), 90000, "Male"),
        new Employee(6, "Sophia Brown", "Development", Arrays.asList(p6), 85000, "Female"),
        new Employee(7, "James Wilson", "Marketing", Arrays.asList(p7), 72000, "Male"),
        new Employee(8, "Olivia Harris", "Development", Arrays.asList(p8), 88000, "Female"),
        new Employee(9, "William Lee", "Sales", Arrays.asList(p9), 78000, "Male"),
        new Employee(10, "Emily Clark", "Development", Arrays.asList(p10), 95000, "Female"));

        return employeeList;
    }

}
