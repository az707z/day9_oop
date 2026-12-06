public class Employee {
    private String id;
    private String name;
    private int salary;

    public Employee() {
    }

    public Employee(String id, String name, int salary) {
        setId(id);
        setName(name);
        setSalary(salary);
    }

    public void setId(String id) {
        if (id != null && id.length() == 10&&id.matches("[0-9]{10}")) {
            this.id = id;
        } else {
            System.out.println("The ID must be exactly 10 characters.");
        }
    }

    public void setId() {
    this.id=id;
    }

    public String getId() {
        return getId();
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }

    public int getAnnualSalary() {
        return salary * 12;
    }

    public int raisedSalary(int percent) {
        salary +=  salary * percent / 100;
        return salary;
    }

    public String toString() {
        return "Employee[id=" + id + ", name=" + name + ", salary=" + salary + "]";
    }
}
