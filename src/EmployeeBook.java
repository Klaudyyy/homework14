public class EmployeeBook {
    private Employee[] employees = new Employee[10];

    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }
        return false;
    }

    public void printAllEmployees() {
        for (Employee emp : employees) {
            if (emp != null) {
                System.out.println(emp);
            }
        }
    }

    public double calculateAverageSalary() {
        int sum = 0;
        int count = 0;
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                break;
            }
            sum = sum + employees[i].getSalary();
            count++;
        }
        if (count == 0) {
            return 0;
        }
        return (double) sum / count;
    }

    public void calculateTaxes(String taxTape) {
        System.out.println();
        switch (taxTape) {
            case "PROPORTIONAL":
                for (int i = 0; i < employees.length; i++) {
                    if (employees[i] == null) {
                        break;
                    }
                    int salary = employees[i].getSalary();
                    double tax = salary * 0.13;
                    System.out.println(employees[i].getName() + " - ЗП: " + salary + ", Налог: " + tax);
                }
                break;
            case "PROGRESSIVE":
                for (int i = 0; i < employees.length; i++) {
                    if (employees[i] == null) {
                        break;
                    }
                    int salary = employees[i].getSalary();
                    double tax;
                    if (salary <= 150) {
                        tax = salary * 0.13;
                    } else if (salary <= 350) {
                        tax = (150 * 0.13) + ((salary - 150) * 0.17);
                    } else {
                        tax = (150 * 0.13) + (200 * 0.17) + ((salary - 350) * 0.21);
                    }
                    System.out.println(employees[i].getName() + " - ЗП: " + salary + " Налог: " + tax);
                }
                break;
            default:
                System.out.println("Неизвестный тип налога. Введите PROPORTIONAL или PROGRESSIVE.");
        }
    }

    public void indexSalary(int department, int percent) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                break;
            }
            if (employees[i].getDepartment() != department) {
                continue;
            }
            int currentSalary = employees[i].getSalary();
            int newSalary = currentSalary + (currentSalary * percent / 100);
            employees[i].setSalary(newSalary);
        }
    }

    public void findFirstByDepartment(int department, int wage) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                break;
            }
            if (employees[i].getDepartment() == department && employees[i].getSalary() > wage) {
                employees[i].printShortInfo();
                System.out.println("Порядковый номер: " + (i + 1));
                break;
            }
        }
    }

    public void printEmloyeesWithSalaryLessThan(int wage, int employeeNumber) {
        int foundCount = 0;
        int i = 0;
        while (i < employees.length && foundCount < employeeNumber) {
            if (employees[i] == null) {
                break;
            }
            if (employees[i].getSalary() < wage) {
                employees[i].printShortInfo();
                foundCount++;
            }
            i++;
        }
    }

    public boolean containsEmployee(Employee employee) {
        for (Employee emp : employees) {
            if (emp != null && emp.equals(employee)) {
                return true;
            }
        }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                break;
            }
            if (employees[i].getId() == id) {
                return employees[i];
            }
        }
        return null;
    }
}
