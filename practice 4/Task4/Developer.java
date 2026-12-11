class Developer extends Employer {
    private String programmingLanguage;

    public Developer(String fullName, double salary, int hireYear, String education, String programmingLanguage) {
        super(fullName, salary, hireYear, education);
        this.programmingLanguage = programmingLanguage;
    }

    public double calculateBonus() {
        return super.calculateBonus() + 5000;
    }

    public String toString() {
        return super.toString() + ", Developer{language='" + programmingLanguage + "'}";
    }

    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Developer developer = (Developer) o;
        return Objects.equals(programmingLanguage, developer.programmingLanguage);
    }

    public int hashCode() {
        return Objects.hash(super.hashCode(), programmingLanguage);
    }
}
