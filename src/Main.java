//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();
        Employee emp1 = new Employee("Иванов Иван", 1, 100);
        System.out.println("Добавление 1: " + book.addEmployee(emp1));
        Employee emp2 = new Employee("Петров Петр", 2, 150);
        System.out.println("Добавление 2: " + book.addEmployee(emp2));
        Employee emp3 = new Employee("Захаров Андрей ", 1, 50);
        System.out.println("Добавление 3: " + book.addEmployee(emp3));
        Employee emp4 = new Employee("Васильев Антон", 5, 378);
        System.out.println("Добавление 4: " + book.addEmployee(emp4));
        Employee emp5 = new Employee("Григорьева Екатерина", 4, 90);
        System.out.println("Добавление 5: " + book.addEmployee(emp5));
        Employee emp6 = new Employee("Сидоров Миша", 2, 100);
        System.out.println("Добавление 6: " + book.addEmployee(emp6));
        Employee emp7 = new Employee("Иванова Маша", 3, 250);
        System.out.println("Добавление 7: " + book.addEmployee(emp7));
        Employee emp8 = new Employee("Зубенко Василий", 4, 150);
        System.out.println("Добавление 8: " + book.addEmployee(emp8));
        Employee emp9 = new Employee("Михайлова Даша", 1, 450);
        System.out.println("Добавление 9: " + book.addEmployee(emp9));
        Employee emp10 = new Employee("Грецкая Анна", 3, 69);
        System.out.println("Добавление 10: " + book.addEmployee(emp10));
        Employee emp11 = new Employee("Глушко Андрей", 2, 100);
        System.out.println("Добавление 11: " + book.addEmployee(emp11));

        System.out.println("Все сотрудники ");
        book.printAllEmployees();

        System.out.println("Средняя зарплата " + book.calculateAverageSalary());

        System.out.println("Налоги PROPORTIONAL ");
        book.calculateTaxes("PROPORTIONAL");

        System.out.println("Налоги PROGRESSIVE ");
        book.calculateTaxes("PROGRESSIVE");

        System.out.println("Индексация отдела 1 на 10% ");
        book.indexSalary(1, 10);

        System.out.println("Поиск первого в отделе 2 с зарплатой > 100");
        book.findFirstByDepartment(2, 100);

        System.out.println("Поиск сотрудников с зарплатой < 200");
        book.printEmloyeesWithSalaryLessThan(200, 3);

        System.out.println("Проверка наличия (по зарплате) " + book.containsEmployee(emp1));

        System.out.println("Получение по id = 3 " + book.getEmployeeById(3));

    }
}