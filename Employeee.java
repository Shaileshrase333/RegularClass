package RegularClass;

public class Employeee {
    private int salary;

    public void setSalary(int s) {
        if (s > 0) {
            salary = s;
        }
    }

    public int getSalary() {
        return salary;
    }

}
