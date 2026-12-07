package lab_10;

public class Faculty {

    private String name;
    private Institute[] institutes;
    private Employee dean; // 0..1

    public Faculty(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Institute[] getInstitutes() {
        return institutes;
    }

    public void setInstitutes(Institute[] institutes) {
        this.institutes = institutes;
    }

    public Employee getDean() {
        return dean;
    }

    public void setDean(Employee dean) {
        this.dean = dean;
    }

    @Override
    public String toString() {
        return "Faculty{name='" + name + "'}";
    }
}
