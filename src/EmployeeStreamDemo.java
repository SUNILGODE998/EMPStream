import java.util.*;
import java.util.stream.*;

public class EmployeeStreamDemo {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Udhav", "IT", 60000),
                new Employee(2, "Shivam", "Finance", 45000),
                new Employee(3, "Ratan", "IT", 70000),
                new Employee(4, "Sumit", "Manager", 40000),
                new Employee(5, "Akshat", "Finance", 80000)
        );

        // 1. Filter: Salary > 50000
        System.out.println();
        List<Employee> highEarners = employees.stream()
                .filter(e -> e.getSalary() > 50000)
                .toList();
        System.out.println("Employees with salary > 50000: " + highEarners);

        // 2. Map: Names in uppercase
        System.out.println();
        List<String> upperNames = employees.stream()
                .map(e -> e.getName().toUpperCase())
                .toList();
        System.out.println("Names in uppercase: " + upperNames);

        // 3. Grouping by department
        System.out.println();
        Map<String, List<Employee>> groupedByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println("Grouped by department: " + groupedByDept);

        // 4. Sorted by salary descending
        System.out.println();
        List<Employee> sortedBySalary = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .toList();
        System.out.println("Sorted by salary: " + sortedBySalary);

        // 5. Average salary
        System.out.println();
        double averageSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);
        System.out.println("Average salary: " + averageSalary);

        // 6. Optional - get first employee
        System.out.println();
        Optional<Employee> firstEmployee = employees.stream().findFirst();
        firstEmployee.ifPresent(e -> System.out.println("First employee (Optional): " + e.getName()));

        // 7. Custom Functional Interface - BonusCalculator
        System.out.println();
        BonusCalculator bonus10Percent = salary -> salary * 1.10;

        System.out.println("Bonus salaries (10% increase):");
        employees.forEach(e -> {
            double newSalary = bonus10Percent.calculate(e.getSalary());
            System.out.println(e.getName() + ": " + newSalary);
        });
    }
}