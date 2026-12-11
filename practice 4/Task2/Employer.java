class Employer {
    private String fullName;
    private double salary;
    private int hireYear;
    private String education;

    public Employer(String fullName, double salary, int hireYear, String education) {
        this.fullName = fullName;
        this.salary = salary;
        this.hireYear = hireYear;
        this.education = education;
    }

    public double getSalary() { return salary; }

    public int calculateExperience() {
        return 2026 - hireYear;
    }

    public double calculateBonus() {
        return (salary * 0.1) + (calculateExperience() * 1000);
    }

    public String getInfo() {
        return "ФИО: " + fullName + ", Стаж: " + calculateExperience() + " лет";
    }

    public String toString() {
        return "Employer{" + "fullName='" + fullName + '\'' + ", salary=" + salary + ", hireYear=" + hireYear + ", education='" + education + '\'' + '}';
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employer employer = (Employer) o;
        return Double.compare(employer.salary, salary) == 0 && hireYear == employer.hireYear && Objects.equals(fullName, employer.fullName) && Objects.equals(education, employer.education);
    }

    public int hashCode() {
        return Objects.hash(fullName, salary, hireYear, education);
    }
}
