class Manager extends Employer {
    private String department;

    public Manager(String fullName, double salary, int hireYear, String education, String department) {
        super(fullName, salary, hireYear, education);
        this.department = department;
    }

    public double calculateBonus() {
        return (getSalary() * 0.2) + super.calculateBonus();
    }

    public String toString() {
        return super.toString() + ", Manager{department='" + department + "'}";
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Manager manager = (Manager) o;
        return Objects.equals(department, manager.department);
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), department);
    }
}
