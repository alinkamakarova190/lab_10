package lab_10;

import java.util.ArrayList;
import java.util.List;

public class Institute {

    private String name;
    private String address;
    private ResearchAssociate[] employees;

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public ResearchAssociate[] getEmployees() {
        return employees;
    }

    public void setEmployees(ResearchAssociate[] employees) {
        this.employees = employees;
    }

    @Override
    public String toString() {
        return "Institute{name='" + name + "', address='" + address + "'}";
    }
}
