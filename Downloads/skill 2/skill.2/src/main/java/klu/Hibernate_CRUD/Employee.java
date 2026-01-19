package klu.Hibernate_CRUD;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {

    @Id
    private int id;
    private String fn;
    private String ln;
    private String Branch;

    public Employee() {
        // required by Hibernate
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFn() { return fn; }
    public void setFn(String fn) { this.fn = fn; }

    public String getLn() { return ln; }
    public void setLn(String ln) { this.ln = ln; }

    public String getBranch() { return Branch; }
    public void setBranch(String branch) { Branch = branch; }
}
