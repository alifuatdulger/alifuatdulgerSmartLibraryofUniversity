package model;

public class Student {
    private int id;
    private String name;
    private String department;

    public Student(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public Student(String name, String department) {
        this.name = name;
        this.department = department;
    }


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }

    @Override
    public String toString() {
        return "ID: " + id + ", İsim: " + name + ", Bölüm: " + department;
    }
}