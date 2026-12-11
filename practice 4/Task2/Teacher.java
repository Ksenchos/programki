class Teacher extends Employer {
    private String subject;

    public Teacher(String fullName, double salary, int hireYear, String education, String subject) {
        super(fullName, salary, hireYear, education);
        this.subject = subject;
    }

    public double calculateBonus() {
        return super.calculateBonus() + (calculateExperience() * 2000);
    }

    public String toString() {
        return super.toString() + ", Teacher{subject='" + subject + "'}";
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Teacher teacher = (Teacher) o;
        return Objects.equals(subject, teacher.subject);
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), subject);
    }
}
