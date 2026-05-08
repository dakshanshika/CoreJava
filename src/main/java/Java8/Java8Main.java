package Java8;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Java8Main {

    public static void main(String[] args) {
        EmployeeRepo employeeRepo = new EmployeeRepo();

        List<Employee> employeeList = employeeRepo.employeeList();

        //Employee(int id, String name, String dept, List<Project> projects, double salary, String gender)

       //1. Basic Filtering & Mapping
        //Get all employees from Development department
        List<String> developmentDepartmentEmployee = employeeList.stream()
                .filter(emp -> emp.getDept().equals("Development"))
                .map(Employee::getName)
                .collect(Collectors.toList());
//        System.out.println(developmentDepartmentEmployee);

        //Get names of all employees

        List<String> allEmployeeName = employeeList.stream()
                .map(Employee::getName)
                .collect(Collectors.toList());

        System.out.println(allEmployeeName);

        //Get employees with salary > 80,000
        List<String> employeSalaryGreaterThan80000 = employeeList.stream()
                .filter(emp -> emp.getSalary() > 80000)
                .map(Employee::getName)
                .collect(Collectors.toList());
        System.out.println(employeSalaryGreaterThan80000);

        //Get all female employees

        List<String> femaleEmployeeList = employeeList.stream()
                .filter(emp -> emp.getGender().equalsIgnoreCase("female"))
                .map(Employee::getName)
                .collect(Collectors.toList());

        System.out.println(femaleEmployeeList);

        //Count total number of employees
        long count = employeeList.stream().count();
        System.out.println(count);

        //2. Sorting & Limiting
        //Sort employees by salary (ascending)

        List<Employee> sortedListOfEmployeeBySalary = employeeList.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .collect(Collectors.toList());

        List<String> sortedListOfEmployeeNamesBySalary = employeeList.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .map(Employee::getName)
                .collect(Collectors.toList());

        System.out.println(sortedListOfEmployeeBySalary);
        System.out.println(sortedListOfEmployeeNamesBySalary);


        //Sort employees by name (descending)
        List<Employee> sortedDescendingEmployeeListByName = employeeList.stream()
                .sorted(Comparator.comparing(Employee::getName).reversed())
                .collect(Collectors.toList());

        List<Employee> sortBySalary = employeeList.stream()
                .sorted((a, b) -> (int) (a.getSalary() - b.getSalary()))
                .collect(Collectors.toList());

        System.out.println(sortBySalary);

//        System.out.println(sortedDescendingEmployeeListByName);

        //Get top 3 highest-paid employees

        List<Employee> collect = employeeList.stream()
                .sorted(Comparator.comparing(Employee::getSalary, Comparator.reverseOrder()))
                .limit(3)
                .collect(Collectors.toList());
        System.out.println(collect);
        //Get lowest-paid employee

        List<Employee> collect1 = employeeList.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .limit(1)
                .collect(Collectors.toList());
        System.out.println(collect1);
        //Get second highest salary employee

        //3. Aggregation
        //Find total salary of all employees

        Double reduce = employeeList.stream()
                .map(Employee::getSalary)
                .reduce((a, b) -> a + b)
                .get();

        System.out.println(reduce);

       employeeList.stream()
                .mapToDouble(Employee::getSalary)
                .average();

        //Find average salary

        DoubleSummaryStatistics collect2 = employeeList.stream()
                .collect(Collectors.summarizingDouble(Employee::getSalary));
        collect2.getAverage();
        System.out.println(collect2);
        //Find maximum salary employee
        //Find minimum salary employee
        employeeList.stream()
                .mapToDouble(Employee::getSalary).min();
        //Count employees in each department

        Map<String, List<String>> collect3 = employeeList.stream()
                .collect(Collectors.groupingBy(Employee::getDept,Collectors.mapping(Employee::getName,Collectors.toList())));

        Map<String, Double> collect4 = employeeList.stream()
                .collect(Collectors.groupingBy(Employee::getGender,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                empList -> empList.stream().mapToDouble(Employee::getSalary).max().getAsDouble()
                        )));


        Map<String, List<String>> collect5 = employeeList.stream()
                .collect(Collectors.groupingBy(Employee::getGender,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                empList -> empList.stream().map(Employee::getName).toList()
                        )
                ));

        System.out.println(collect5);

        //Group employees by salary range (e.g., <70k, 70–90k, >90k)

        Map<String, List<Employee>> collect6 = employeeList.stream()
                .collect(Collectors.groupingBy(
                        emp -> {
                            if (emp.getSalary() < 70000) return "<70k";
                            else if (emp.getSalary() > 90000) return ">90k";
                            else return "70k<>90k";
                        }
                ));
        System.out.println(collect6);

        Map<String, List<String>> collect7 = employeeList.stream()
                .collect(Collectors.groupingBy(
                        emp -> {
                            if (emp.getSalary() < 70000) return "<70k";
                            else if (emp.getSalary() > 90000) return ">90k";
                            else return "70k<>90k";
                        }
                        , Collectors.mapping(Employee::getName, Collectors.toList())));

        System.out.println(collect7);

        Map<String,List<EmployeeWithSalary>> jabardastList
        =employeeList.stream()
                .collect(Collectors.groupingBy(
                        emp -> {
                            if (emp.getSalary() < 70000) return "<70k";
                            else if (emp.getSalary() > 90000) return ">90k";
                            else return "70k<>90k";
                        }
                        , Collectors.collectingAndThen(Collectors.toList(),
                                empList->empList.stream()
                                        .map(emp->new EmployeeWithSalary(emp.getName(),emp.getSalary()))
                                        .collect(Collectors.toList())
                        )));

        System.out.println(jabardastList);

//        List<String> list = Arrays.asList("1", "2", "3");
//        list.set(1,"6");
//        System.out.println(list);
//
//        List<Integer> integers = List.of(1, 2, 3, 4);
//        integers.set(1,6);
//        System.out.println(integers);

    }
}

class EmployeeWithSalary{

    String name;
    Double salary;

    public EmployeeWithSalary(String name, Double salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "EmployeeWithSalary{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
