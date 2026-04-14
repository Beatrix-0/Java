public class Student {
    private String name ;
    private double cgp;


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

    public Student( String name , Double cgp){
        this.name = name ;
        this.cgp = cgp;
    }
}
