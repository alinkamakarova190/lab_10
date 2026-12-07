package lab_10;

public class Participation {

    private int hours;

    public Participation(int hours) {
        this.hours = hours;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    @Override
    public String toString() {
        return "Participation{hours=" + hours + "}";
    }
}
