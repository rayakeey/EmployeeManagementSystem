import java.util.Scanner ;public class Main {

    public static void main(String[] args) {
        System.out.println("Employee Management System");
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of employees");
        int n = scanner.nextInt();

        for (int i = 0; i<n; i++) {
            System.out.println("Employee " + (i+1));
        }

        Employee employee = new Employee();
        employee.setFirstName("Emma");
        employee.setLastName("Wilson");
        employee.setSalary(350000.0);

        System.out.println(employee);
    }
}