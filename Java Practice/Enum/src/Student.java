public class Student {
    private int id;
    private String name;
    private double cgp;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCgp() {
        return cgp;
    }

    public void setCgp(double cgp) {
        this.cgp = cgp;
    }
    public Student() {}
    public Student(int id, String name, double cgp) {
        this.id = id;
        this.name = name;
        this.cgp = cgp;
    }

}
