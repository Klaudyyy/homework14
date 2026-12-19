public class Employee {
    private String name;
    private int department;
    private int salary;
    private int id;
    private static int nextId = 1;

    public Employee(String name, int department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.id = nextId;
        nextId++;
    }

    public String getName() {
        return this.name;
    }

    public int getDepartment() {
        return this.department;
    }

    public int getSalary() {
        return this.salary;
    }

    public int getId() {
        return this.id;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Id: " + id + ", Имя: " + name + ", Отдел: " + department + ", Зарплата: " + salary;
    }

    public void printShortInfo() {
        System.out.println("Имя: " + name + ", зарплата: " + salary);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Employee other = (Employee) o;
        return this.salary == other.getSalary();

    }
}